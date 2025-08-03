package but_univ_lille.sae302.model.computing;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.opencsv.bean.HeaderColumnNameMappingStrategy;

import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;
import but_univ_lille.sae302.model.datas.contained_classes.NullContainer;
import but_univ_lille.sae302.util.Observable;

public class Classifier implements Observable {
	private ClassContainer currentClass;
	private List<Classifiable> datas;
	private Map<Column, Extremum> extremums = new HashMap<>();
	private PropertyChangeSupport changeSupport;

	public void setAmplitudes(Map<Column, Double[]> extremums) {
		for (Entry<Column, Double[]> entry: extremums.entrySet()) {
			this.extremums.put(entry.getKey(), new Extremum(entry.getValue()[1], entry.getValue()[0]));
		}
	}

	public Classifier() {
		changeSupport = new PropertyChangeSupport(this); // subject MVC
		currentClass = new NullContainer();
	}
	
	public Classifier(List<Classifiable> datas) {
		this.datas = new ArrayList<>(datas);
		this.extremums = new HashMap<>();
		this.setAmplitudes(this.getMinAndMax());
	}

	
	public void setCurrentClass(ClassContainer aClass) {
		if (aClass.equals(currentClass))
		{
			return;
		}

		currentClass = aClass;

		HeaderColumnNameMappingStrategy<Classifiable> ms = new HeaderColumnNameMappingStrategy<>();
		ms.setType(aClass.getActualClass());
		if (!aClass.isNull()) {
			try {
				this.datas = ParseCSV.load(aClass.getClassFile(), aClass.getActualClass());
				this.extremums = new HashMap<>();
				this.setAmplitudes(this.getMinAndMax());
			} catch (IOException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	public ClassContainer getCurrentClass() {
		return currentClass;
	}

	public Map<Column, Double[]> getMinAndMax() {
		Map<Column, Double[]> minAndMax = new HashMap<>();
		for (Classifiable elm : this.datas) {
			for (Data c: elm.getDatas()) {
				this.updateExtremum(minAndMax, elm, c.getColumn());
			}
		}
		return minAndMax;
	}
	
	public void updateExtremum(Map<Column, Double[]> extremums, Classifiable elm, Column col) {
		if (!col.getQualitative()) { // Qualitative donc double
			if (extremums.get(col) == null) {
				extremums.put(col, new Double[] { (Double) elm.getValue(col), (Double) elm.getValue(col) });
			} else if ((Double) elm.getValue(col) < extremums.get(col)[0]) {
				extremums.get(col)[0] = (Double) elm.getValue(col);
			} else if ((Double) elm.getValue(col) > extremums.get(col)[1]) {
				extremums.get(col)[1] = (Double) elm.getValue(col);
			}
		}
	}
	
	public Map<Column, Extremum> getExtremums() {
		return this.extremums;
	}

	public List<Classifiable> getDatas() {
		return this.datas;
	}
	
	public List<Point> getDatasForChart(Column p1, Column p2) {
		List<Point> result = new ArrayList<>();
		for (Classifiable elm: this.datas) {
			result.add(new Point(elm.getValue(p1), elm.getValue(p2), elm));
		}
		return result;
	}

	public boolean add(Classifiable data) {
		boolean result = this.datas.add(data);
		this.setAmplitudes(this.getMinAndMax());

		notifyListeners("add", null, null);
		return result;
	}

	public List<Classifiable> nearestNeighbors(Classifiable e, int k, Normalizer norm, Distance d) {
		ArrayList<Classifiable> result = new ArrayList<>();
		List<DistanceElement> distances = new ArrayList<>();
		for (Classifiable data : this.datas) {
			// Tableau des distances
			
			Double distanceValue = d.distance(e, data, this.extremums, norm);
			
			distances.add(new DistanceElement(data, distanceValue));
		}
		Collections.sort(distances);
		for (DistanceElement elm : distances.subList(0, (k < this.getDatas().size()? k : this.getDatas().size() ))) {
			result.add(elm.getElement());
		}
		return result;
	}
	
	public Object classify(Classifiable elm, int k, Normalizer norm, Distance d) {
		List<Classifiable> neighbors = this.nearestNeighbors(elm, k, norm, d);
		HashMap<Object, Integer> results = new HashMap<>();		
		for (Classifiable data: neighbors) {
			if (results.containsKey(data.getToClassify())) {
				results.put(data.getToClassify(), results.get(data.getToClassify())+1);
			} else {
				results.put(data.getToClassify(), 1);
			}
		}		
		return mostPopularKey(results);
	}
	
	public Object mostPopularKey(Map<Object, Integer> registers) {
		int max = 0;
		Object result = null;
		for (Entry<Object, Integer> entry: registers.entrySet()) {
			if (entry.getValue() > max) {
				result = entry.getKey();
				max = entry.getValue();
			}
		}
		return result;
	}
	
	public Double getTotalStrength(int k, Double trainingPercent, Normalizer norm, Distance d) {
		int totalCycles = 0;
		double totalPercent = 0.0;
		int totalDatas = this.getDatas().size();
		
		int start = 0; // On démarre par le premier segment de test
		int end = start + (int) Math.round(trainingPercent * totalDatas); // Il y a 20% du nombre de valeurs entre start et end
		
		while (end < totalDatas && start != end) {
			totalPercent += this.percentGoodGuess(start, end, k, norm, d);
			totalCycles++;
			start += (int) Math.round(trainingPercent * totalDatas); // On décale le segment de test
			end += (int) Math.round(trainingPercent * totalDatas); // On décale le segment de test
		}
		if (totalCycles != 0) {
			return totalPercent/totalCycles;
		}
		return 0.0;
	}
	
	public double percentGoodGuess(int start, int end, int k, Normalizer norm, Distance d) {
		List<Classifiable> toClassify = new ArrayList<>(this.getDatas().subList(start, end)); // Liste des éléments à tester selon le pourcentage de test
		Classifier dataSet = new Classifier(this.getDatas());
		dataSet.getDatas().removeAll(toClassify); // On enlève les données qu'on veut tester
		return dataSet.numberOfGoodGuess(toClassify, k, norm, d)/Double.valueOf(toClassify.size());
	}
	
	public int numberOfGoodGuess(List<Classifiable> elements, int k, Normalizer norm, Distance d) {
		int goods = 0;
		for (Classifiable data: elements) {
			if (this.classify(data, k, norm, d).equals(data.getToClassify())) {
				// Bonne classification
				goods++;
			}
		}
		return goods;
	}
	
	@Override
	public void addListener(PropertyChangeListener listener) {
		changeSupport.addPropertyChangeListener(listener);
	}

	@Override
	public void removeListener(PropertyChangeListener listener) {
		changeSupport.removePropertyChangeListener(listener);
	}

	@Override
	public void notifyListeners(String propertyName, Object oldValue, Object newValue) {
		changeSupport.firePropertyChange(propertyName, oldValue, newValue);
	}
}
