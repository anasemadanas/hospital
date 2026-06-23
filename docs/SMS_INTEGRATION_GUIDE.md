# SMS integration guide

`SMS_MESSAGE` stores queue/history state and `SMS_TEMPLATE` holds reusable content. The scheduled processor sends pending messages through `SmsProviderFactory`; `LocalSmsProvider` is the default safe placeholder. Supported states include pending, retrying, sent, and failed.

Select a provider with `HOSPITAL_SMS_PROVIDER`; credentials belong in deployment secrets. External adapters must implement idempotency, timeouts, redacted logs, and delivery status mapping. See [integration documentation](integrations/FINANCIAL_ID_MESSAGING.md).
