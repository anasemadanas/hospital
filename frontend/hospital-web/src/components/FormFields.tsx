import { type InputHTMLAttributes } from "react";
import { useFormContext } from "react-hook-form";
export function TextField({
  name,
  label,
  ...props
}: { name: string; label: string } & InputHTMLAttributes<HTMLInputElement>) {
  const {
    register,
    formState: { errors },
  } = useFormContext();
  return (
    <label className="field">
      {label}
      <input {...register(name)} {...props} />
      {errors[name] && <small>{String(errors[name]?.message)}</small>}
    </label>
  );
}
