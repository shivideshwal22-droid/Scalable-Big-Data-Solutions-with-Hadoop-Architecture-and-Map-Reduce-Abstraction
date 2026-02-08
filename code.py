from sklearn.cluster import KMeans
import pandas as pd
import matplotlib.pyplot as plt

# Load dataset
df = pd.read_csv("Retail_Transactions_Dataset.csv")

# Select features
X = df[['Total_Items','Total_Cost']]

# Train KMeans
kmeans = KMeans(n_clusters=3, random_state=42)
df['Cluster'] = kmeans.fit_predict(X)

# Visualization
plt.scatter(df['Total_Items'], df['Total_Cost'], c=df['Cluster'], cmap='viridis')
plt.xlabel('Total Items')
plt.ylabel('Total Cost')
plt.title('Customer Segmentation by K-Means')
plt.show()
