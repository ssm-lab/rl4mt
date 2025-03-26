import pandas as pd
import matplotlib.pyplot as plt

df = pd.read_csv('policyExplorationReward.csv', header=None)
labels = [0.01, 0.2, 0.4, 0.6, 0.8]

for index, row in df.iterrows():
    plt.plot(row.cumsum(), label=f'Uncertainty = {labels[index]}')

plt.xlabel('Episode Number')
plt.ylabel('Cumulative Reward')
plt.title('Cumulative Reward')
plt.legend()
plt.show()