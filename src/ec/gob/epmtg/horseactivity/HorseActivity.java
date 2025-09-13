package ec.gob.epmtg.horseactivity;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;

public class HorseActivity extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.main);
        //requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(new HorseView(this));
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.horse, menu);
		return true;
	}

}
