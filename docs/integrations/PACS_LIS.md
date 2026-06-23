# PACS and LIS

PACS adapters expose image references only; images must remain in PACS/object storage and be retrieved using short-lived authorized URLs. Use DICOMweb/QIDO-RS/WADO-RS or a vendor adapter, with patient/study matching safeguards.

## Implemented PACS/DICOM foundation

`DICOM_STUDY_REFERENCE` holds metadata only: study UID, accession number, patient identity reference, modality, description, study time, series/instance counts, status, and PACS storage reference. Pixel data is never stored in Oracle. `PacsConnector` and its factory are the DICOMweb/vendor boundary; the included `local` connector returns no external images.

The integration API supports metadata registration, filtered study lookup, and study image-reference lookup. A production connector must enforce patient/study authorization and issue short-lived retrieval references.

LIS adapters submit laboratory orders and retrieve results. Enforce test-code mapping, idempotent order references, result provenance, and clinical review workflow before posting results to the medical record.
