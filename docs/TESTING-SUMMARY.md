# API Testing Summary

The supplied **Patient & Appointment API Testing** evidence document contains 20 pages.

| Test | Endpoint | Observed result |
|---|---|---|
| Create patient | POST /api/patients | 201 Created |
| Get patient by ID | GET /api/patients/1 | 200 OK |
| Patient not found | GET /api/patients/999 | 404 Not Found |
| Get all doctors | GET /api/doctors | 200 OK |
| Doctor not found | GET /api/doctors/999 | 404 Not Found |
| Book appointment | POST /api/appointments/book | 201 Created |
| Get all appointments | GET /api/appointments | 200 OK |
| Get appointment by ID | GET /api/appointments/1 | 200 OK |
| Get appointments by patient | GET /api/appointments/patient/1 | 200 OK |
| Doctor appointments by date | GET /api/appointments/doctor/1?date=2027-01-10 | 200 OK |
| Cancel appointment | PATCH /api/appointments/1/cancel | 200 OK |
| Verify cancelled appointment | GET /api/appointments/1 | 200 OK; status CANCELLED |
| Appointment not found | GET /api/appointments/999 | 404 Not Found |
| Invalid patient appointment lookup | GET /api/appointments/patient/999 | 404 Not Found |
| Book with invalid doctor | POST /api/appointments/book | 500 Internal Server Error (observed in supplied screenshot) |
| Book follow-up | POST /api/appointments/book | 201 Created |
| Confirm follow-up response | POST /api/appointments/book | 201 Created; appointment ID 2, BOOKED |
| Reject past appointment date | POST /api/appointments/book | 400 Bad Request |
| Reject missing appointment time | POST /api/appointments/book | 400 Bad Request |
| Appointment booking validation | POST /api/appointments/book | 400 Bad Request |

## Note
This summary reports the results shown in the supplied screenshots. In particular, the invalid-doctor booking test is recorded as HTTP 500 and should be investigated; do not treat that case as a passing 404 test.
