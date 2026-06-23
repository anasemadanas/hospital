import { EmptyState } from "../components/Ui";
export function PlaceholderPage({ module }: { module: string }) {
  return (
    <section>
      <h1>{module}</h1>
      <EmptyState title={`${module} module`} />
    </section>
  );
}
