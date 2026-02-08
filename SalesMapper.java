import java.io.IOException;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class SalesMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {
    @Override
    protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
 
        if (key.get() == 0 && value.toString().contains("Transaction_ID")) {
            return;
        }

        String[] fields = value.toString().split(",");
        if (fields.length > 5) {
            String product = fields[3]; // Product column
            double totalCost = 0.0;
            try {
                totalCost = Double.parseDouble(fields[5]); // Total_Cost column
            } catch (NumberFormatException e) {
                // Skip invalid records
            }
            context.write(new Text(product), new DoubleWritable(totalCost));
        }
    }
}
