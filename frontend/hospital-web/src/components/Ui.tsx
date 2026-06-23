import type { ButtonHTMLAttributes, ReactNode } from "react";
export function Loading() {
  return <div className="state">Loading…</div>;
}
export function EmptyState({ title = "Nothing here yet" }: { title?: string }) {
  return (
    <div className="state">
      <h3>{title}</h3>
      <p>This area is ready for its workflow.</p>
    </div>
  );
}
export function ErrorState({ message }: { message: string }) {
  return <div className="state error">{message}</div>;
}
export function Button(p: ButtonHTMLAttributes<HTMLButtonElement>) {
  return <button {...p} className={`button ${p.className ?? ""}`} />;
}
export function Modal({
  open,
  title,
  children,
  onClose,
}: {
  open: boolean;
  title: string;
  children: ReactNode;
  onClose(): void;
}) {
  return open ? (
    <div className="modal-backdrop" onMouseDown={onClose}>
      <section className="modal" onMouseDown={(e) => e.stopPropagation()}>
        <header>
          <h2>{title}</h2>
          <Button onClick={onClose}>×</Button>
        </header>
        {children}
      </section>
    </div>
  ) : null;
}
export function DataTable<T>({
  rows,
  columns,
}: {
  rows: T[];
  columns: { header: string; cell: (row: T) => ReactNode }[];
}) {
  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            {columns.map((c) => (
              <th key={c.header}>{c.header}</th>
            ))}
          </tr>
        </thead>
        <tbody>
          {rows.map((r, i) => (
            <tr key={i}>
              {columns.map((c) => (
                <td key={c.header}>{c.cell(r)}</td>
              ))}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
