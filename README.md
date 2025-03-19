# RL4MT prototype

### for the paper _Learning Complex Model Transformations by Reinforcement Learning with Uncertain Human Guidance_.


## Setup guide
- Download the [Eclipse Modeling Package](https://www.eclipse.org/downloads/packages/) (Verified version: `2024‑12 R`)
  - Recommended: set `-Xms512m` and `-Xmx4096m` in `eclipse.ini`
- Install [VIATRA](https://projects.eclipse.org/projects/modeling.viatra) (Verified version: `2.9.1`)
- Check out the contents of the [/plugins](plugins) folder of this repository and import them into the running Eclipse instance
- Generate the model, edit, and editor code using the `genmodel` in [/plugins/ca.mcmaster.ssm.rl4mt.examples.lake.metamodel/src](/plugins/ca.mcmaster.ssm.rl4mt.examples.lake.metamodel/src)
- Create a suitable Run configuration

## Plugin architecture

![Alt text](doc/plugin-dependencies.jpg?raw=true "Plugin dependencies")
