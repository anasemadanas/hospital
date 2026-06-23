# Ambulance and emergency-code operations

`/api/emergency-operations` provides the controlled ambulance and hospital-code workflow. Ambulances may be registered, tracked by current location/status, crewed with active staff, dispatched, marked on scene, and completed. A vehicle can be dispatched only while `AVAILABLE`; completing the dispatch returns it to `AVAILABLE`.

Code alerts are intentionally limited to `CODE_BLUE` and `CODE_RED`. Alert creation and escalation each enqueue an in-app notification to the supplied operational recipient and write an audit entry. Resolving an alert prevents later escalation. The included notification is queued metadata only; delivery is handled by the existing notification infrastructure.

All operations require `EMERGENCY_MANAGE`. GPS ingestion, CAD/911 integration, automatic geofencing, and mass-recipient escalation trees remain adapter-level production integrations and are not enabled by this foundation.
