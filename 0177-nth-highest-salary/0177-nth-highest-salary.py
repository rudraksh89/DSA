import pandas as pd

def nth_highest_salary(employee: pd.DataFrame, N: int) -> pd.DataFrame:
    s = employee['salary'].drop_duplicates()
    ans = s.nlargest(N).iloc[-1] if N > 0 and len(s) >= N else None
    return pd.DataFrame({f'getNthHighestSalary({N})' : [ans]})