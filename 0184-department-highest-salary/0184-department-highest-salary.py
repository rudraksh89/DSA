import pandas as pd

def department_highest_salary(employee: pd.DataFrame, department: pd.DataFrame) -> pd.DataFrame:
    maxs = employee[employee['salary'] == employee.groupby('departmentId')['salary'].transform('max')]
    ans = maxs.merge(department,left_on='departmentId',right_on='id')
    return ans[['name_y','name_x','salary']].rename(columns={
        'name_y' : 'Department',
        'name_x' : 'Employee',
        'salary' : 'Salary'
    })
    


    