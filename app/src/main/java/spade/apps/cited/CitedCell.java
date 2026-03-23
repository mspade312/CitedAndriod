package spade.apps.cited;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.text.Html;
import java.util.ArrayList;


import spadeapps.cited.R;

public class CitedCell extends ArrayAdapter<String> {
	private final Activity context;
	private final ArrayList selectedTemplate;
	
	public CitedCell(Activity context, ArrayList selectedTemplate) {
		super(context, R.layout.multi_cell_layout, selectedTemplate);
		this.context = context;
		this.selectedTemplate = selectedTemplate;

	}

	@Override
	public View getView(int position, View view, ViewGroup parent) {
		LayoutInflater inflater = context.getLayoutInflater();
		View rowView = inflater.inflate(R.layout.multi_cell_layout, null, true);

		TextView citeText = (TextView) rowView.findViewById(R.id.multiCiteText);
		citeText.setText(Html.fromHtml(getItem(position)));

		return rowView;

	}
}