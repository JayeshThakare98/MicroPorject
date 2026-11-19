# API reference

All business services accept and return JSON. Lists accept zero-based `page`, `size` from 1–100, `sort`, and `direction=asc|desc`. Sort and search names are whitelisted.

| Service | Method | URL | Purpose |
|---|---|---|---|
| Department | POST | `/api/departments` | Create (201) |
| Department | GET | `/api/departments` | List/search: `search=departmentName\|departmentCode\|location&q=...` |
| Department | GET, PUT, DELETE | `/api/departments/{id}` | Read, replace, delete |
| Student | POST | `/api/students` | Create (201) |
| Student | GET | `/api/students` | List/search: `search=firstName\|city\|course&q=...`; optional departmentId |
| Student | GET, PUT, DELETE | `/api/students/{id}` | Read, replace, delete |
| Student | GET | `/api/students/{id}/details` | Student plus department information/availability |
| Teacher | POST | `/api/teachers` | Create (201) |
| Teacher | GET | `/api/teachers` | List/search: `search=firstName\|specialization\|qualification&q=...`; optional departmentId |
| Teacher | GET, PUT, DELETE | `/api/teachers/{id}` | Read, replace, delete |
| Teacher | GET | `/api/teachers/{id}/details` | Teacher plus department information/availability |

Expected success statuses: GET/PUT 200, POST 201, DELETE 204. Errors use `{timestamp,status,error,message,path}` with 400 invalid, 404 missing, 409 duplicate, 500 unexpected. Student/Teacher details return `departmentAvailable:false` when a remote lookup falls back.

Example Department body: `{"departmentName":"Computer Science","departmentCode":"CSE","description":"Computing","location":"North Block","contactEmail":"cse@example.edu","status":"ACTIVE"}`

Example Student body: `{"firstName":"Asha","lastName":"Rao","email":"asha@example.edu","phoneNumber":"9876543210","course":"BSc Computer Science","departmentId":1,"status":"ACTIVE"}`

Example Teacher body: `{"firstName":"Dev","lastName":"Shah","email":"dev@example.edu","phoneNumber":"9876543211","qualification":"MSc","specialization":"Networks","experienceYears":5,"departmentId":1,"status":"ACTIVE"}`
