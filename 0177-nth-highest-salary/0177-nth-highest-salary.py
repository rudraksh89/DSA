import pandas as pd

def nth_highest_salary(employee: pd.DataFrame, N: int) -> pd.DataFrame:
    salaries = employee['salary'].drop_duplicates().sort_values(ascending=False)

    ans = None
    if N > 0 and len(salaries) >= N:
        ans = salaries.iloc[N-1]

    return pd.DataFrame({f'getNthHighestSalary({N})': [ans]})