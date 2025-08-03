package but_univ_lille.sae302.model.datas.classes;

import java.util.ArrayList;
import java.util.List;

import com.opencsv.bean.CsvBindByName;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.computing.Data;

public class Pokemon implements Classifiable {
	public static final List<Column> columns = new ArrayList<>();

	@CsvBindByName(column = "base_egg_steps")
	public double baseEggSteps;

	@CsvBindByName(column = "capture_rate")
	public double captureRate;

	@CsvBindByName(column = "experience_growth")
	public double experienceGrowth;

	@CsvBindByName(column = "speed")
	public double speed;

	@CsvBindByName(column = "is_legendary")
	public boolean legendary;


	public Pokemon() {}

	public Pokemon(double baseEggSteps, double captureRate, double experienceGrowth, double speed,
			boolean legendary) {
		this.baseEggSteps = baseEggSteps;
		this.captureRate = captureRate;
		this.experienceGrowth = experienceGrowth;
		this.speed = speed;
		this.legendary = legendary;
	}

	public List<Data> getDatas() {
		init();
		List<Data> values = new ArrayList<>();
		values.add(new Data(Pokemon.columns.get(0), this.baseEggSteps));
		values.add(new Data(Pokemon.columns.get(1), this.captureRate));
		values.add(new Data(Pokemon.columns.get(2), this.experienceGrowth));
		values.add(new Data(Pokemon.columns.get(3), this.speed));

		return values;
	}

	public List<Column> getColumns() {
		Pokemon.init();
		return Pokemon.columns;
	}

	public static void init() {
		if (Pokemon.columns.size() == 0) {
			Pokemon.columns.add(new Column("base_egg_steps"));
			Pokemon.columns.add(new Column("capture_rate"));
			Pokemon.columns.add(new Column("experience_growth"));
			Pokemon.columns.add(new Column("speed"));
		}
	}

	public Object getToClassify() {
		return this.legendary;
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
		return "[" + "base_egg_steps=" + this.baseEggSteps + ";" + "capture_rate="
				+ this.captureRate + ";" + "experience_growth=" + this.experienceGrowth + ";"
				+ "speed=" + this.speed + ";" + "legendary=" + this.legendary + "]";
	}

	@Override
	public void setToClassify(Object toClassify) {
		this.legendary = (Boolean) toClassify;
	}
}
