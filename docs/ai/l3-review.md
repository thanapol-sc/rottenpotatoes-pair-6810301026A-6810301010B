# Review of docs/ai/l3-draft.md
Reviewers: phiphunamo and thanapol-sc. Checked against docs/intent/movie-filter.md and SMART.

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด หรือเก็บ |
|---|---|---|
| 23: "shall reject the call with an error that names the five allowed ratings" (REQ-10) | ผู้ปกครองเลือกจาก 5 ค่าบนหน้าจอ ไม่ได้พิมพ์เอง ลูกค้าไม่ได้ขอ | ตัด |
| 22: "shall return an empty list and shall not throw an exception" (REQ-9) | ตอบ open question ข้อ 1 แทนลูกค้า และ exception เป็นคำของโค้ด | แก้: ถาม customer proxy ว่าเมื่อไม่มีหนังจะให้เห็นอะไร |
| 41: "The selection takes one call" (AC-1.5) | one call วัดจากโค้ด ไม่ใช่สิ่งที่ผู้ใช้เห็น จึงไม่ Measurable | ตัด |
| 18: "shall accept exactly one rating per call" (REQ-5) | ตอบ open question ข้อ 2 แทนลูกค้า | แก้: ถาม customer proxy ว่าเลือกหลาย rating ได้ไหม |
| 21: "their relative order shall be deterministic" (REQ-8) | deterministic เป็นคำของโค้ด ลูกค้าไม่ได้ขอ tie-break | ตัด |
| 80: "### Story 3: Clear empty result" | เป็น sad path ของ story 1 ไม่ใช่ story ใหม่ | แก้: เป็นบรรทัด Sad path ของบัตรใบที่ 1 |
| 63: "Scenario: Selection is not one of the five ratings (sad path)" | มาจาก REQ-10 ที่ตัดแล้ว ผู้ใช้เลือกค่าที่ไม่มีบนหน้าจอไม่ได้ | ตัด |
| 70: "### Story 2: Newest first" | ตรงกับ Proposed outcome บรรทัดที่สองของ intent แต่ newest ยังต้องถามความหมาย | แก้: เป็นบัตรใบที่ 2 เรียงรายการหนัง และถาม customer proxy ว่า newest คืออะไร |
| 110: "**Suitability is not the same as rating.**" | ข้อกังวลที่ถูกต้อง ผู้ปกครองอาจคาดหวังมากกว่า rating | เก็บ |
| 34: "I want to select one rating and see only the movies with that rating" | ตรงกับ Proposed outcome ของ intent ผู้ใช้เห็นและทดสอบได้ | เก็บ เป็นบรรทัด Happy ของบัตรใบที่ 1 |

Kept: ร่างแยกสมมติฐานในหัวข้อ 3 และ 4 ออกมาเองและบอกว่าเดา (เช่น newest คือวันออกฉาย) ทำให้รู้ว่าต้องถาม customer proxy ข้อใด
Counts: แก้ 4 ตัด 4 เก็บ 2
Customer proxy: <ใครยืนยันบัตรทั้งสามใบ เมื่อใด>
