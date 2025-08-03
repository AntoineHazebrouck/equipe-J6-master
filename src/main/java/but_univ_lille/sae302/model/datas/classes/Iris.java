package but_univ_lille.sae302.model.datas.classes;

import java.util.ArrayList;
import java.util.List;

import com.opencsv.bean.CsvBindByName;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.computing.Data;

public class Iris implements Classifiable {
	public static final List<Column> columns = new ArrayList<>();

	@CsvBindByName(column = "sepal.length")
	public double sepalLength;

	@CsvBindByName(column = "sepal.width")
	public double sepalWidth;

	@CsvBindByName(column = "petal.length")
	public double petalLength;

	@CsvBindByName(column = "petal.width")
	public double petalWidth;

	@CsvBindByName(column = "variety")
	public String variety;

	public Iris() {}

	public Iris(double sepalLength, double sepalWidth, double petalLength, double petalWidth,
			String variety) {
		this.sepalLength = sepalLength;
		this.sepalWidth = sepalWidth;
		this.petalLength = petalLength;
		this.petalWidth = petalWidth;
		this.variety = variety;
	}


	public List<Data> getDatas() {
		init();
		List<Data> values = new ArrayList<>();
		values.add(new Data(Iris.columns.get(0), this.sepalLength));
		values.add(new Data(Iris.columns.get(1), this.sepalWidth));
		values.add(new Data(Iris.columns.get(2), this.petalLength));
		values.add(new Data(Iris.columns.get(3), this.petalWidth));
		return values;
	}

	public static void init() {
		if (Iris.columns.isEmpty()) {
			Iris.columns.add(new Column("sepal.length"));
			Iris.columns.add(new Column("sepal.width"));
			Iris.columns.add(new Column("petal.length"));
			Iris.columns.add(new Column("petal.width"));
		}
	}

	public Object getToClassify() {
		return this.variety;
	}

	public Object getValue(Column prop) {
		for (Data c : this.getDatas()) {
			if (c.getColumn().equals(prop)) {
				return c.getValue();
			}
		}
		return null;
	}

	public String toString() {
		return "[" + "sepal.length=" + this.sepalLength + ";" + "sepal.width=" + this.sepalWidth
				+ ";" + "petal.length=" + this.petalLength + ";" + "petal.width=" + this.petalWidth
				+ ";" + "variety=" + this.variety + "]";
	}

	public List<Column> getColumns() {
		Iris.init();
		return Iris.columns;
	}

	@Override
	public void setToClassify(Object toClassify) {
		this.variety = toClassify.toString();
	}
}
