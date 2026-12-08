# Review of docs/ai/l4-testcases.md
Reviewers: phiphunamo and thanapol-sc. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).
Drafted by: assistant (Claude Opus 5.5), with the instructor's permission (LINE, 8 Dec 2026); phiphunamo checked every row and can explain each decision.

Partitions used (worksheet 2.1): releaseDate = before 1968-11-01 / on or after 1968-11-01 / null; rating = none (null) / present.
Boundary values: 1968-10-31 and 1968-11-01. Middle value after the boundary: 1997-12-20.

## ส่วนที่ 1: test case

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 9: TC-01 requiresRating 1950-06-15 → false | ค่ากลางของ partition ก่อนวันขอบ ผลมาจาก @return ของ requiresRating | เก็บ |
| 10: TC-02 requiresRating 1968-10-31 → false | ค่าขอบ วันสุดท้ายก่อนวันขอบ ตรงกับ test ที่ kit ให้ไว้ | เก็บ |
| 11: TC-03 requiresRating 1968-11-01 → true | ค่าขอบ วันแรกที่ต้องมี rating ("on or after") | เก็บ |
| 12: TC-04 requiresRating 1968-11-02 → true | ไม่ใช่ค่าขอบของ contract อยู่ partition เดียวกับ TC-03 และ TC-05 | ตัด |
| 13: TC-05 requiresRating 1994-09-10 → true | ค่ากลางของ partition ตั้งแต่วันขอบ | เก็บ |
| 14: TC-06 requiresRating 1900-01-01 → false | ซ้ำ partition กับ TC-01 และปี 1900 สร้าง Movie ไม่ได้ (กฎปี 1930) | ตัด |
| 15: TC-07 requiresRating LocalDate.MIN → false | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| 16: TC-08 requiresRating LocalDate.MAX → true | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| 17: TC-09 requiresRating null → NullPointerException | partition null ผลมาจาก @throws | เก็บ |
| 18: TC-10 isAllowed 1950-06-15, null → true | ช่องเดียวกับ TC-12 (ก่อนวันขอบ × ไม่มี rating) ซึ่งใช้ค่าขอบอยู่แล้ว | ตัด |
| 19: TC-11 isAllowed 1950-06-15, G → true | ช่องเดียวกับ TC-13 (ก่อนวันขอบ × มี rating) | ตัด |
| 20: TC-12 isAllowed 1968-10-31, null → true | ค่าขอบ × ไม่มี rating ผลมาจาก "no rating is required" ตรงกับ test ที่ kit ให้ไว้ | เก็บ |
| 21: TC-13 isAllowed 1968-10-31, NC-17 → true | ค่าขอบ × มี rating ผลมาจาก "rating is present" ใช้ใน TODO 3.1 | เก็บ |
| 22: TC-14 isAllowed 1968-11-01, null → false | @return เดิมสัญญาแค่กรณี true ไม่ได้สัญญาว่าช่องนี้ได้ false ร่างเดาเองโดยไม่ระบุในส่วนที่ 3 | แก้: แก้ contract เป็น "true if and only if" (โจทย์ 2d) แล้วเก็บ ใช้ใน TODO 3.2 |
| 23: TC-15 isAllowed 1968-11-01, G → true | ค่าขอบ × มี rating ใช้ใน TODO 3.1 | เก็บ |
| 24: TC-16 isAllowed 1968-11-01, PG → true | contract สนใจแค่มีหรือไม่มี rating ค่าตัวแทนหนึ่งค่า (TC-15) พอ ร่างเองก็บอกไว้ในบรรทัด 54 | ตัด |
| 25: TC-17 isAllowed 1968-11-01, PG-13 → true | เหตุผลเดียวกับ TC-16 | ตัด |
| 26: TC-18 isAllowed 1968-11-01, R → true | เหตุผลเดียวกับ TC-16 | ตัด |
| 27: TC-19 isAllowed 1968-11-01, NC-17 → true | เหตุผลเดียวกับ TC-16 | ตัด |
| 28: TC-20 isAllowed 1968-11-02, null → false | 1968-11-02 ไม่ใช่ค่าขอบ ซ้ำช่องเดียวกับ TC-14 | ตัด |
| 29: TC-21 isAllowed 1994-09-10, PG-13 → true | ค่ากลาง × มี rating | เก็บ |
| 30: TC-22 isAllowed 2026-11-24, null → false | ค่ากลาง × ไม่มี rating ผลถูกเมื่อ contract แก้ตาม TC-14 แล้ว | เก็บ |
| 31: TC-23 isAllowed 1900-01-01, null → true | ซ้ำช่องเดียวกับ TC-12 และปี 1900 เป็นเรื่องของกฎปี 1930 ใน Movie | ตัด |
| 32: TC-24 isAllowed LocalDate.MAX, null → false | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| 33: TC-25 isAllowed null, null → NullPointerException | partition null ผลมาจาก @throws | เก็บ |
| 34: TC-26 isAllowed null, G → NullPointerException | null แม้มี rating ก็ต้อง throw ตาม @throws ใช้ใน TODO 3.3 | เก็บ |
| 35: TC-27 MPAA_START → 1968-11-01 | ไม่ใช่พฤติกรรมของ method ค่านี้ถูกตรวจอยู่แล้วผ่าน TC-02 และ TC-03 | ตัด |

## ส่วนที่ 2: ค่าที่ร่างเพิ่มเอง

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 44: "Boundary values: 1968-10-31 (just below), 1968-11-01 (on), 1968-11-02 (just above)." | ค่าขอบของ contract มีสองค่าที่อยู่คนละ partition 1968-11-02 อยู่ partition เดียวกับ 1968-11-01 | แก้: เหลือ 1968-10-31 และ 1968-11-01 |
| 45: "Extra extremes: LocalDate.MIN and LocalDate.MAX." | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| 54: "I used all five constants ... on the start date" | contract สนใจแค่มีหรือไม่มี rating | แก้: ตัวแทนหนึ่งค่าต่อฝั่งของขอบ (G ที่วันขอบ, NC-17 วันก่อนขอบ) |
| 55: "DP2×RT1 → false" | @return เดิมไม่ได้สัญญาช่องนี้ ร่างเดาโดยไม่ระบุว่าเดา | แก้: ถูกเมื่อ contract แก้ตามโจทย์ 2d แล้ว |
| 56: "date 1968-10-31, 1968-11-01, 1968-11-02, crossed with null and present ratings" | 1968-11-02 ไม่ใช่ค่าขอบ | แก้: ไขว้เฉพาะ 1968-10-31 และ 1968-11-01 |

## ส่วนที่ 3: กรณีที่ contract ไม่ตัดสิน และสมมติฐาน

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 61: rating ใดถูกต้องสำหรับวันใด | ถูก contract สัญญาแค่ว่ามี rating ก็ผ่าน ไม่ใช่เรื่องของ class นี้ | เก็บ |
| 62: หนังปี 1900 ที่ไม่มี rating "allowed" ในระบบหรือไม่ | ถูก กฎปี 1930 เป็นของ Movie ตาม Javadoc ของ class | เก็บ (และดูแถวเพิ่มด้านล่าง) |
| 63: วันที่ในอนาคตใช้ได้หรือไม่ | contract บอกว่า "every movie released on or after" ครอบคลุมทุกวันแล้ว ไม่ใช่กรณีที่ไม่ตัดสิน | ตัด |
| 64: private constructor | ไม่ใช่พฤติกรรมที่ test แบบกล่องดำตรวจได้ | ตัด |
| 65: exception อื่นนอกจาก NullPointerException | ถูก contract ระบุเพียง NullPointerException | เก็บ |
| 66: concurrency | class ไม่มี state และเป็น pure function ตาม Javadoc ไม่มีอะไรให้ test | ตัด |
| 67: แก้ MPAA_START ด้วย reflection | อยู่นอก test แบบกล่องดำ ร่างก็บอกเอง | ตัด |
| 68: 1968-11-01 ถูกต้องทางประวัติศาสตร์หรือไม่ | ถูก contract เป็นตัวตัดสินผลที่คาด | เก็บ |
| 71: Javadoc เป็น oracle เดียว | ถูก | เก็บ |
| 72: Rating มีห้าค่า | ถูก ตรงกับ prompt | เก็บ |
| 73: ใช้ปฏิทิน ISO ของ LocalDate | ถูก | เก็บ |
| 74: null rating หมายถึงไม่มี rating | ไม่ใช่สมมติฐาน @param ของ rating เขียนไว้แล้ว | ตัด |
| 75: ไม่มี side effect | ไม่ใช่สมมติฐาน Javadoc ของ class บอกว่าเป็น pure function | ตัด |
| 76: แต่ละ test ไม่ขึ้นกับลำดับ | ถูก | เก็บ |
| 77: กฎปี 1930 อยู่นอกขอบเขต | ไม่ใช่สมมติฐาน Javadoc ของ class เขียนไว้แล้ว | ตัด |

## แถวที่เพิ่ม

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| (ไม่มีในส่วนที่ 3) isAllowed ตั้งแต่ 1968-11-01 และไม่มี rating | ร่างไม่ได้ระบุว่า @return เดิมไม่ตัดสินช่องนี้ ทั้งที่ใส่ผล false ไว้ใน TC-14, TC-20, TC-22, TC-24 | เพิ่ม: เป็นกรณีที่ contract ไม่ตัดสิน จึงแก้ contract ในโจทย์ 2d |
| (ไม่มีในร่าง) ค่าขอบของกฎปี 1930: 1929-12-31 ถูกปฏิเสธ, 1930-01-01 รับ | เป็นค่าขอบของ Movie ไม่ใช่ของ ReleasePolicy ร่างจึงไม่มี แต่ต้องมี test | เพิ่ม: ส่งไป MovieTest (โจทย์ 4a) |

Kept: ร่างแยก null ของวันที่เป็น partition ของตัวเอง และทดสอบ null ทั้งเมื่อไม่มีและมี rating (TC-25, TC-26) ตรงกับ @throws ที่ไม่ขึ้นกับ rating
Counts: แก้ 5 ตัด 22 เพิ่ม 2 เก็บ 20
Contract changed: @return ของ isAllowed จาก "true if {@code rating} is present, or if no rating is required on {@code releaseDate}" เป็น "true if and only if {@code rating} is present or no rating is required on {@code releaseDate}"
