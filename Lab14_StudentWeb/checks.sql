SELECT * FROM public.student_groups ORDER BY id;
SELECT * FROM public.students ORDER BY id;
SELECT s.last_name, s.first_name, g.group_name
FROM public.students s JOIN public.student_groups g ON s.group_id = g.id
ORDER BY s.id;
