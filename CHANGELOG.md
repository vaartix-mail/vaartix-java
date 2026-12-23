# Changelog

## Unreleased

- `emails().list(ListEmailsRequest)`: filter the email list by `tag`, `domainId`, `since` and `until`
  (strings, `Instant`, `OffsetDateTime` or `LocalDate`), plus `status`, `search`, `days` and `apiKeyId`.
  `list(limit, before)` is unchanged.

## 0.1.0

- First release: send (with idempotency keys, scheduling, tags, attachments and open/click tracking),
  batch send, get, list and cancel emails, update domain tracking defaults, manage webhook
  endpoints and deliveries, and `WebhookVerifier` (Standard Webhooks), including the receiving
  server's reply (`diagnosticCode`) for delays and bounces.
