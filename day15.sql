-- ============================================
-- DAY 15 - TASK 13
-- SQL Practice
-- ============================================

-- 1. Find employees earning more than 50000

SELECT *
FROM employees
WHERE salary > 50000;

-- ============================================

-- 2. Find department with maximum employees

SELECT
    d.department_name,
    COUNT(e.employee_id) AS employee_count
FROM department d
         INNER JOIN employees e
                    ON d.department_id = e.department_id
GROUP BY d.department_name
ORDER BY employee_count DESC
    LIMIT 1;

-- ============================================

-- 3. Display average salary by department

SELECT
    d.department_name,
    AVG(e.salary) AS average_salary
FROM department d
         INNER JOIN employees e
                    ON d.department_id = e.department_id
GROUP BY d.department_name;

-- ============================================

-- 4. Display employee count department-wise

SELECT
    d.department_name,
    COUNT(e.employee_id) AS employee_count
FROM department d
         LEFT JOIN employees e
                   ON d.department_id = e.department_id
GROUP BY d.department_name
ORDER BY d.department_name;