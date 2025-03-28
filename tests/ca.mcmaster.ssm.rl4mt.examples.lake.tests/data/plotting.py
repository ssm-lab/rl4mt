import pandas as pd
import matplotlib.pyplot as plt

def process_advised_synthetic(df, u_values):
    average_cumulative_reward_dict = {}
    for i, u in enumerate(u_values):
        group = df.iloc[i::len(u_values)].reset_index(drop=True)
        cumulative_sum = group.cumsum(axis=1)
        average_cumulative_reward = cumulative_sum.mean(axis=0)
        average_cumulative_reward_dict[u] = average_cumulative_reward
    average_cumulative_reward_df = pd.DataFrame.from_dict(average_cumulative_reward_dict, orient='index')
    average_cumulative_reward_df.columns = range(average_cumulative_reward_df.shape[1])
    return average_cumulative_reward_df

def process_unadvised(df):
    cumulative = df.cumsum(axis=1)
    average = cumulative.mean(axis=0)
    return pd.DataFrame([average])

def plot(random_processed, unadvised_processed, advised_processed, title, show_log=True, show_linear=True, save=False, show=True):
    colors = ['orange', 'yellowgreen', 'dodgerblue', 'darkviolet', 'hotpink', 'black', 'black']
    labels = ['Advice@u=0.0', 'Advice@u=0.2', 'Advice@u=0.4', 'Advice@u=0.6', 'Advice@u=0.8', 'No advice', 'Random']

    def plot_variant(ax, yscale='linear'):
        lines = []
        for i in range(advised_processed.shape[0]):
            line, = ax.plot(advised_processed.columns, advised_processed.iloc[i], label=labels[i], color=colors[i])
            lines.append(line)
            
        line_no_advice, = ax.plot(unadvised_processed.columns, unadvised_processed.iloc[0], label=labels[-2], color=colors[-2], linestyle="--")
        lines.append(line_no_advice)
        
        line_random, = ax.plot(random_processed.columns, random_processed.iloc[0], label=labels[-1], color=colors[-1], linestyle=":")
        lines.append(line_random)

        ax.set_title(title, fontweight="normal")
        ax.set_xlabel("Episode", fontweight="normal")
        ax.set_ylabel("Cumulative Reward", fontweight="normal")
        ax.set_ylim([1 if yscale == 'log' else 0, 10000])
        ax.set_yscale(yscale)
        legend_loc = 'lower right' if yscale == 'log' else 'upper left'
        ax.legend(lines, labels, loc=legend_loc)

        return ax.figure

    if show_linear:
        fig, ax = plt.subplots(figsize=(8, 6))
        plot_variant(ax, yscale='linear')
        plt.tight_layout()
        if save:
            fig.savefig(f"{title}_linear.pdf", bbox_inches='tight')
        if show:
            plt.show()
        else:
            plt.close()

    if show_log:
        fig, ax = plt.subplots(figsize=(8, 6))
        plot_variant(ax, yscale='log')
        plt.tight_layout()
        if save:
            fig.savefig(f"{title}_log.pdf", bbox_inches='tight')
        if show:
            plt.show()
        else:
            plt.close()

def process_and_plot(file_name, save=False, show=True):
    random_data = pd.read_csv('random.csv', header=None) 
    random_processed = process_unadvised(random_data)

    unadvised_data = pd.read_csv('unadvised.csv', header=None) 
    unadvised_processed = process_unadvised(unadvised_data)

    advised_data = pd.read_csv(file_name, header=None)
    u_values = [0.0, 0.2, 0.4, 0.6, 0.8]
    advised_processed = process_advised_synthetic(advised_data, u_values)
    plot(random_processed, unadvised_processed, advised_processed, title=file_name.replace(".csv", ""), save=save, show=show)

if __name__ == "__main__":
    print("Enter the name of the advised data CSV file")
    print("[advisedAll.csv, advisedHoles.csv, advisedHuman10.csv, advisedHuman5.csv]")
    file_name = input("File name: ")

    show_input = input("Show plots? (y/n): ")
    show = show_input == 'y'

    save_input = input("Save plots? (y/n): ")
    save = save_input == 'y'

    try:
        process_and_plot(file_name, save=save, show=show)
    except FileNotFoundError:
        print(f"Error: File '{file_name}' not found.")

