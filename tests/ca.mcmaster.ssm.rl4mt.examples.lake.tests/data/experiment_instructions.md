1. Run random agent ~ 2min
	1. On line 500 `runRandomAgent()`
	2. Rename `policyExplorationReward.csv` to `random.csv`
2. Run unadvised agent ~ 5min
	1. On line 500 `runUnadvisedAgent()`
	2. Rename `policyExplorationReward.csv` to `unadvised.csv`
3. Run advised agent (all) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(ALL)`
	2. Rename `policyExplorationReward.csv` to `advisedAll.csv`
4. Run advised agent (holes & goal) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(HOLES_AND_GOAL)`
	2. Rename `policyExplorationReward.csv` to `advisedHolesAndGoal.csv`
5. Run advised agent (human 10) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(HUMAN10)`
	2. Rename `policyExplorationReward.csv` to `advisedHuman10.csv`
6. Run advised agent (human 5) ~ 40 min
	1. On line 500 `runAdvisedAgentSingleAdvisor(HUMAN5)`
	2. Rename `policyExplorationReward.csv` to `advisedHuman5.csv`
7. Run Coop 10% ~ 10 min
	1. On line 500 `runAdvisedAgentCoop(CoopExperimentMode.SEQUENTIAL_10)`
	2. `runAdvisedAgentCoop(CoopExperimentMode.PARALLEL_10)`
	3. Rename `policyExplorationReward.csv` to `advisedCoop10.csv`
8. Run Coop 5% ~ 10 min
	1. On line 500 `runAdvisedAgentCoop(CoopExperimentMode.SEQUENTIAL_5)`
	2. `runAdvisedAgentCoop(CoopExperimentMode.PARALLEL_5)`
	3. Rename `policyExplorationReward.csv` to `advisedCoop5.csv`