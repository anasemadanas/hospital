import tseslint from "typescript-eslint";
export default tseslint.config(
  {
    ignores: ["dist/**", "node_modules/**", "*.js", "*.d.ts", "*.tsbuildinfo"],
  },
  {
    files: ["src/**/*.{ts,tsx}"],
    languageOptions: { parser: tseslint.parser },
    rules: {},
  },
);
