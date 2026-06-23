import { zodResolver } from "@hookform/resolvers/zod";
import { FormProvider, useForm } from "react-hook-form";
import { z } from "zod";
import { Navigate, useLocation } from "react-router-dom";
import { useAuth } from "./AuthContext";
import { TextField } from "../components/FormFields";
import { Button, ErrorState } from "../components/Ui";
const schema = z.object({
  username: z.string().min(1, "Username is required"),
  password: z.string().min(1, "Password is required"),
});
type Values = z.infer<typeof schema>;
export function LoginPage() {
  const { user, login } = useAuth(),
    location = useLocation(),
    form = useForm<Values>({ resolver: zodResolver(schema) });
  if (user) return <Navigate to="/dashboard" replace />;
  const submit = async (v: Values) => {
    try {
      await login(v.username, v.password);
    } catch {
      form.setError("root", {
        message: "Sign-in failed. Check your credentials and try again.",
      });
    }
  };
  return (
    <main className="login">
      <FormProvider {...form}>
        <form onSubmit={form.handleSubmit(submit)}>
          <h1>Hospital Portal</h1>
          <p>Secure enterprise access</p>
          <TextField name="username" label="Username" autoComplete="username" />
          <TextField
            name="password"
            label="Password"
            type="password"
            autoComplete="current-password"
          />
          {form.formState.errors.root && (
            <ErrorState message={form.formState.errors.root.message!} />
          )}
          <Button type="submit" disabled={form.formState.isSubmitting}>
            {form.formState.isSubmitting ? "Signing in…" : "Sign in"}
          </Button>
        </form>
      </FormProvider>
    </main>
  );
}
