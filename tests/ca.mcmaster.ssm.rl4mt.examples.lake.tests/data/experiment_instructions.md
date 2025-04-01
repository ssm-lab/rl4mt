1. Run random agent ~ 2min
	1. On line 500 `runRandomAgent()`
	2. Rename `rewardData.csv` to `randomRewardData.csv`

2. Run unadvised agent ~ 5min
	1. On line 500 `runUnadvisedAgent()`
	2. Rename `rewardData.csv` to `unadvisedRewardData.csv`

3. Run advised agent (all) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(ALL)`
	2. Rename `rewardData.csv` to `allRewardData.csv`

4. Run advised agent (holes & goal) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(HOLES_AND_GOAL)`
	2. Rename `rewardData.csv` to `holesAndGoalRewardData.csv`

5. Run advised agent (human 10) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(HUMAN10)`
	2. Rename `rewardData.csv` to `human10RewardData.csv`

6. Run advised agent (human 5) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(HUMAN5)`
	2. Rename `rewardData.csv` to `human5RewardData.csv`

7. Run Coop 10% ~ 10 min
	1. On line 500 `runAdvisedAgentCoop(CoopExperimentMode.SEQUENTIAL_10)`
	2. Rename `rewardData.csv` to `coop10SequentialRewardData.csv`

    1. On line 500 `runAdvisedAgentCoop(CoopExperimentMode.PARALLEL_10)`
	3. Rename `rewardData.csv` to `coop10ParallelRewardData.csv`

8. Run Coop 5% ~ 10 min
	1. On line 500 `runAdvisedAgentCoop(CoopExperimentMode.SEQUENTIAL_5)`
    2. Rename `rewardData.csv` to `coop5SequentialRewardData.csv`

	1. `runAdvisedAgentCoop(CoopExperimentMode.PARALLEL_5)`
	2. Rename `rewardData.csv` to `coop5ParallelRewardData.csv`