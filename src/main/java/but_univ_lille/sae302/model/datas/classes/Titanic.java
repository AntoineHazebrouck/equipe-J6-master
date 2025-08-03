package but_univ_lille.sae302.model.datas.classes;

import java.util.ArrayList;
import java.util.List;

import com.opencsv.bean.CsvBindByName;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.computing.Data;

public class Titanic implements Classifiable {
	public static final List<Column> columns = new ArrayList<>();

	@CsvBindByName(column = "Pclass")
	public double pclass;

	@CsvBindByName(column = "Sex")
	public String sex;

	@CsvBindByName(column = "Age")
	public double age;

	@CsvBindByName(column = "SibSp")
	public double sibsp;

	@CsvBindByName(column = "Parch")
	public double parch;

	@CsvBindByName(column = "Fare")
	public double fare;

	@CsvBindByName(column = "Embarked")
	public char embarked;

	@CsvBindByName(column = "Name")
	public String name;

	@CsvBindByName(column = "Survived")
	public Integer survived;

	public Titanic() {}

	public Titanic(double pclass, String sex, double age, double sibsp, double parch, double fare,
			char embarked, String name, Integer survived) {
		this.pclass = pclass;
		this.sex = sex;
		this.age = age;
		this.sibsp = sibsp;
		this.parch = parch;
		this.fare = fare;
		this.embarked = embarked;
		this.name = name;
		this.survived = survived;
	}

	@Override
	public List<Data> getDatas() {
		init();
		List<Data> values = new ArrayList<>();
		values.add(new Data(Titanic.columns.get(0), this.pclass));
		values.add(new Data(Titanic.columns.get(1), this.sex));
		values.add(new Data(Titanic.columns.get(2), this.age));
		values.add(new Data(Titanic.columns.get(3), this.sibsp));
		values.add(new Data(Titanic.columns.get(4), this.parch));
		values.add(new Data(Titanic.columns.get(5), this.fare));
		values.add(new Data(Titanic.columns.get(6), this.embarked));

		return values;
	}

	public static void init() {
		if (Titanic.columns.isEmpty()) {
			Titanic.columns.add(new Column("Pclass"));
			Titanic.columns.add(new Column("Sex", true));
			Titanic.columns.add(new Column("Age"));
			Titanic.columns.add(new Column("SibSp"));
			Titanic.columns.add(new Column("Parch"));
			Titanic.columns.add(new Column("Fare"));
			Titanic.columns.add(new Column("Embarked", true));
		}
	}

	@Override
	public Object getToClassify() {
		return this.survived;
	}

	@Override
	public Object getValue(Column prop) {
		for (Data c : this.getDatas()) {
			if (c.getColumn().equals(prop)) {
				return c.getValue();
			}
		}
		return null;
	}

	public List<Column> getColumns() {
		Titanic.init();
		return Titanic.columns;
	}

	@Override
	public void setToClassify(Object toClassify) {
		this.survived = (Integer) toClassify;
	}

	@Override
	public String toString() {
		return """
			pclass = %s;
			sex = %s;
			age = %s;
			sibsp = %s;
			parch = %s;
			fare = %s;
			embarked = %s;
			name = %s;
			survived = %s;
				""".formatted(
					pclass,
					sex,
					age,
					sibsp,
					parch,
					fare,
					embarked,
					name,
					survived
				);
	}
}
