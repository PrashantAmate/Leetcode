# Write your MySQL query statement below
WITH p AS (
    SELECT patient_id, MIN(test_date) pos_date
    FROM covid_tests
    WHERE result = 'Positive'
    GROUP BY patient_id
),
n AS (
    SELECT c.patient_id, MIN(c.test_date) neg_date
    FROM covid_tests c
    JOIN p ON c.patient_id = p.patient_id
    WHERE c.result = 'Negative' AND c.test_date > p.pos_date
    GROUP BY c.patient_id
)
SELECT pa.patient_id, pa.patient_name, pa.age,
       DATEDIFF(n.neg_date, p.pos_date) AS recovery_time
FROM p
JOIN n ON p.patient_id = n.patient_id
JOIN patients pa ON pa.patient_id = p.patient_id
ORDER BY recovery_time, patient_name;