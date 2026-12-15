import pandas as pd

def total_time(employees: pd.DataFrame) -> pd.DataFrame:
    employees['diff'] = employees['out_time'] - employees['in_time']
    return employees.groupby(['event_day','emp_id'])['diff'].sum().reset_index().rename(columns={
        'event_day' : 'day',
        'diff' : 'total_time'
    })