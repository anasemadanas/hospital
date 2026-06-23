import { useMemo, useState } from "react";
import { useForm } from "react-hook-form";
import { z } from "zod";
import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";
import { Link, useNavigate, useParams } from "react-router-dom";
import { api } from "../api/client";
import { useAuth } from "../auth/AuthContext";
import {
  Button,
  DataTable,
  EmptyState,
  ErrorState,
  Loading,
  Modal,
} from "../components/Ui";
import type { ModuleConfig } from "./coreOperations";
type Row = Record<string, unknown>;
const unwrap = (value: unknown) => (value as { data?: unknown }).data ?? value;
const toRows = (value: unknown): Row[] => {
  const data = unwrap(value) as { content?: Row[] };
  return Array.isArray(data) ? data : (data.content ?? []);
};
const rowId = (row: Row) =>
  Number(
    row.id ?? Object.entries(row).find(([key]) => key.endsWith("Id"))?.[1],
  );
const convert = (value: string, type?: string) =>
  type === "number" && value !== "" ? Number(value) : value;
function RecordForm({
  config,
  initial,
  onSave,
  onClose,
}: {
  config: ModuleConfig;
  initial?: Row;
  onSave(value: Record<string, unknown>): void;
  onClose(): void;
}) {
  const form = useForm<Record<string, string>>({
    defaultValues: Object.fromEntries(
      config.fields.map((field) => [
        field.name,
        String(initial?.[field.name] ?? ""),
      ]),
    ),
  });
  const schema = useMemo(
    () =>
      z.object(
        Object.fromEntries(
          config.fields.map((field) => [
            field.name,
            field.required
              ? z.string().trim().min(1, `${field.label} is required`)
              : z.string().optional(),
          ]),
        ),
      ),
    [config],
  );
  return (
    <form
      className="crud-form"
      onSubmit={form.handleSubmit((values) => {
        const checked = schema.safeParse(values);
        if (!checked.success) {
          checked.error.issues.forEach((issue) =>
            form.setError(String(issue.path[0]), { message: issue.message }),
          );
          return;
        }
        onSave(
          Object.fromEntries(
            config.fields.map((field) => [
              field.name,
              convert(values[field.name] ?? "", field.type),
            ]),
          ),
        );
      })}
    >
      {config.fields.map((field) => (
        <label className="field" key={field.name}>
          {field.label}
          {field.type === "textarea" ? (
            <textarea {...form.register(field.name)} />
          ) : (
            <input type={field.type ?? "text"} {...form.register(field.name)} />
          )}
          {form.formState.errors[field.name] && (
            <small>{form.formState.errors[field.name]?.message}</small>
          )}
        </label>
      ))}
      <div className="actions">
        <Button type="button" onClick={onClose}>
          Cancel
        </Button>
        <Button type="submit" disabled={form.formState.isSubmitting}>
          {initial ? "Save changes" : "Create"}
        </Button>
      </div>
    </form>
  );
}
export function CrudModulePage({ config }: { config: ModuleConfig }) {
  const { can } = useAuth();
  const queryClient = useQueryClient();
  const navigate = useNavigate();
  const [search, setSearch] = useState("");
  const [status, setStatus] = useState("");
  const [editing, setEditing] = useState<Row>();
  const [formOpen, setFormOpen] = useState(false);
  const params = new URLSearchParams({ size: "20" });
  if (search) params.set("search", search);
  if (status) params.set("status", status);
  const list = useQuery({
    queryKey: ["crud", config.slug, search, status],
    queryFn: async () =>
      toRows((await api.get(`${config.endpoint}?${params}`)).data),
  });
  const save = useMutation({
    mutationFn: (value: Record<string, unknown>) =>
      editing
        ? api.put(`${config.endpoint}/${rowId(editing)}`, value)
        : api.post(config.endpoint, value),
    onSuccess: () => {
      setFormOpen(false);
      setEditing(undefined);
      queryClient.invalidateQueries({ queryKey: ["crud", config.slug] });
    },
  });
  const remove = useMutation({
    mutationFn: (id: number) => api.delete(`${config.endpoint}/${id}`),
    onSuccess: () =>
      queryClient.invalidateQueries({ queryKey: ["crud", config.slug] }),
  });
  const statusAction = useMutation({
    mutationFn: (id: number) =>
      api.post(`${config.endpoint}/${id}/${config.statusAction!.path}`),
    onSuccess: () =>
      queryClient.invalidateQueries({ queryKey: ["crud", config.slug] }),
  });
  if (list.isLoading) return <Loading />;
  if (list.isError)
    return (
      <ErrorState message={`Could not load ${config.title.toLowerCase()}.`} />
    );
  const data = list.data ?? [];
  const exportCsv = () => {
    const keys = Array.from(new Set(data.flatMap((row) => Object.keys(row))));
    const csv = [
      keys.join(","),
      ...data.map((row) =>
        keys.map((key) => JSON.stringify(row[key] ?? "")).join(","),
      ),
    ].join("\n");
    const url = URL.createObjectURL(new Blob([csv], { type: "text/csv" }));
    const link = document.createElement("a");
    link.href = url;
    link.download = `${config.slug}.csv`;
    link.click();
    URL.revokeObjectURL(url);
  };
  return (
    <section>
      <div className="page-heading">
        <div>
          <h1>{config.title}</h1>
          <p>
            Manage {config.title.toLowerCase()} and related operational data.
          </p>
        </div>
        <div className="actions">
          {config.exportable && can(config.permissions.view) && (
            <Button onClick={exportCsv}>Export CSV</Button>
          )}
          {can(config.permissions.create ?? "") && (
            <Button
              onClick={() => {
                setEditing(undefined);
                setFormOpen(true);
              }}
            >
              New {config.title.slice(0, -1)}
            </Button>
          )}
        </div>
      </div>
      <div className="filters">
        {config.search !== false && (
          <input
            value={search}
            onChange={(event) => setSearch(event.target.value)}
            placeholder="Search"
          />
        )}
        {config.status && (
          <input
            value={status}
            onChange={(event) => setStatus(event.target.value)}
            placeholder="Status"
          />
        )}
      </div>
      {data.length === 0 ? (
        <EmptyState title={`No ${config.title.toLowerCase()} found`} />
      ) : (
        <DataTable
          rows={data}
          columns={[
            {
              header: "Record",
              cell: (row) => (
                <Link to={`/${config.slug}/${rowId(row)}`}>
                  {String(
                    row.fullName ??
                      row.patientName ??
                      row.departmentName ??
                      row.clinicName ??
                      row.name ??
                      row.code ??
                      rowId(row),
                  )}
                </Link>
              ),
            },
            { header: "Status", cell: (row) => String(row.status ?? "-") },
            {
              header: "Actions",
              cell: (row) => (
                <div className="row-actions">
                  {config.detail && (
                    <Button
                      onClick={() => navigate(`/${config.slug}/${rowId(row)}`)}
                    >
                      View
                    </Button>
                  )}
                  {config.mutable && can(config.permissions.update ?? "") && (
                    <Button
                      onClick={() => {
                        setEditing(row);
                        setFormOpen(true);
                      }}
                    >
                      Edit
                    </Button>
                  )}
                  {config.statusAction &&
                    can(config.permissions.action ?? "") && (
                      <Button
                        disabled={statusAction.isPending}
                        onClick={() => statusAction.mutate(rowId(row))}
                      >
                        {config.statusAction.label}
                      </Button>
                    )}
                  {config.mutable && can(config.permissions.delete ?? "") && (
                    <Button
                      disabled={remove.isPending}
                      onClick={() =>
                        window.confirm("Soft-delete this record?") &&
                        remove.mutate(rowId(row))
                      }
                    >
                      Delete
                    </Button>
                  )}
                </div>
              ),
            },
          ]}
        />
      )}
      {formOpen && (
        <Modal
          open
          title={editing ? `Edit ${config.title}` : `New ${config.title}`}
          onClose={() => setFormOpen(false)}
        >
          <RecordForm
            config={config}
            initial={editing}
            onClose={() => setFormOpen(false)}
            onSave={save.mutate}
          />
          {save.isError && <ErrorState message="Could not save the record." />}
        </Modal>
      )}
    </section>
  );
}
export function CrudDetailPage({ config }: { config: ModuleConfig }) {
  const { id = "" } = useParams();
  const detail = useQuery({
    queryKey: ["detail", config.slug, id],
    queryFn: async () =>
      unwrap((await api.get(`${config.endpoint}/${id}`)).data) as Row,
    enabled: !!id && !!config.detail,
  });
  if (detail.isLoading) return <Loading />;
  if (detail.isError)
    return <ErrorState message="Could not load this record." />;
  if (!detail.data) return <EmptyState title="Record not found" />;
  return (
    <section>
      <Link to={`/${config.slug}`}>Back to {config.title}</Link>
      <h1>{config.title} details</h1>
      <dl className="detail-grid">
        {Object.entries(detail.data).map(([key, value]) => (
          <>
            <dt key={`${key}-label`}>{key}</dt>
            <dd key={key}>
              {typeof value === "object"
                ? JSON.stringify(value)
                : String(value ?? "-")}
            </dd>
          </>
        ))}
      </dl>
    </section>
  );
}
