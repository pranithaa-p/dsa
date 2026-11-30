1SELECT
2    s.student_id,
3    s.student_name,
4    sub.subject_name,
5    COUNT(e.student_id) AS attended_exams
6FROM Students s
7CROSS JOIN Subjects sub
8LEFT JOIN Examinations e
9    ON s.student_id = e.student_id
10   AND sub.subject_name = e.subject_name
11GROUP BY
12    s.student_id,
13    s.student_name,
14    sub.subject_name
15ORDER BY
16    s.student_id,
17    sub.subject_name;