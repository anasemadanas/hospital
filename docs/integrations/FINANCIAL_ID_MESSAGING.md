# Insurance, payments, national ID, SMS, and email

Insurance and payment interfaces are intentionally vendor-neutral. Concrete adapters must use tokenized payment flows; never send or store card data in the Hospital API. National-ID verification requires a lawful basis, consent/audit controls, and encrypted transport.

SMS and email external adapter base classes are placeholders. Configure provider selection and credentials through the deployment secret manager. Preserve queue history, delivery state, provider message IDs, retry attempts, and redacted error logs.
