# Лаб 16 — Тест дизайны хүснэгт

## 1. Equivalence Partitioning (EP)

### basePrice(age)

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 төгрөг |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 төгрөг |
| E4 | Том хүн | 18 <= age <= 64 | 10000 төгрөг |
| E5 | Ахмад | 65 <= age <= 120 | 4000 төгрөг |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

### finalPrice(age, weekend, groupSize)

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F2 | Энгийн өдөр | weekend = false | Суурь үнэд нэмэгдэлгүй |
| F3 | Амралтын өдөр | weekend = true | Суурь үнэд 20% нэмнэ |
| F4 | Жижиг бүлэг | 1 <= groupSize <= 9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | Нэмэгдлийн дараах үнээс 15% хөнгөлнө |

## 2. Boundary Value Analysis (BVA)

| Зааг | Тестлэх утгууд | Яагаад |
|---|---|---|
| -1 / 0 | -1, 0 | Хүчингүй нас ба үнэгүй нас |
| 5 / 6 | 5, 6 | Багачууд ба хүүхдийн зааг |
| 17 / 18 | 17, 18 | Хүүхэд ба том хүний зааг |
| 64 / 65 | 64, 65 | Том хүн ба ахмадын зааг |
| 120 / 121 | 120, 121 | Зөвшөөрөгдөх дээд нас ба хүчингүй нас |
| 0 / 1 | 0, 1 | Бүлгийн хамгийн бага хэмжээ |
| 9 / 10 | 9, 10 | Бүлгийн хөнгөлөлтийн зааг |
| false / true | false, true | Энгийн болон амралтын өдөр |

## 3. Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|---|---|---|---|
| T1 | basePrice(-1) | IllegalArgumentException | E1 |
| T2 | basePrice(0) | 0 | E2 |
| T3 | basePrice(5) | 0 | E2 |
| T4 | basePrice(6) | 5000 | E3 |
| T5 | basePrice(17) | 5000 | E3 |
| T6 | basePrice(18) | 10000 | E4 |
| T7 | basePrice(64) | 10000 | E4 |
| T8 | basePrice(65) | 4000 | E5 |
| T9 | basePrice(120) | 4000 | E5 |
| T10 | basePrice(121) | IllegalArgumentException | E6 |
| T11 | finalPrice(30, false, 1) | 10000 | F2, F4 |
| T12 | finalPrice(30, true, 1) | 12000 | F3, F4 |
| T13 | finalPrice(30, false, 9) | 10000 | F4 |
| T14 | finalPrice(30, false, 10) | 8500 | F5 |
| T15 | finalPrice(30, true, 10) | 10200 | F3, F5 |
| T16 | finalPrice(30, false, 0) | IllegalArgumentException | F1 |
| T17 | finalPrice(30, false, -1) | IllegalArgumentException | F1 |
| T18 | finalPrice(12, true, 1) | 6000 | E3, F3 |
| T19 | finalPrice(70, true, 1) | 4800 | E5, F3 |
| T20 | finalPrice(3, true, 10) | 0 | E2, F3, F5 |

## Тест дизайны дүгнэлт

EP техникээр оролтын утгуудыг ижил үр дүнтэй ангиудад хуваасан.
BVA техникээр ангиудын хил болон хилтэй зэргэлдээ утгуудыг сонгосон.
Насны 5/6, 17/18, 64/65, 120/121 заагуудыг тусгайлан шалгана.
Бүлгийн 9/10 зааг болон weekend-ийн false/true утгыг шалгана.
Хүлээгдэх үр дүнг TicketPricing.java файлын Javadoc спецификациас тооцсон.
Одоогоор хэрэгжүүлэлтийн алдаатай кодыг засахгүй.
