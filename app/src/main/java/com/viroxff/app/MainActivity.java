package com.viroxff.app;
import android.app.Activity; import android.os.Bundle; import android.content.Context; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.Gravity; import android.view.inputmethod.InputMethodManager; import android.widget.*;
public class MainActivity extends Activity {
 private final int bg=Color.rgb(7,9,13), panel=Color.rgb(18,23,30), mint=Color.rgb(53,231,197);
 private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);showLogin();}
 private GradientDrawable shape(int c,int s){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(dp(16));if(s!=0)d.setStroke(dp(1),s);return d;}
 private TextView label(String v,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(v);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
 private void showLogin(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setGravity(Gravity.CENTER);root.setPadding(dp(24),dp(28),dp(24),dp(24));root.setBackgroundColor(bg);
 ImageView logo=new ImageView(this);logo.setImageResource(R.drawable.virox_logo);logo.setScaleType(ImageView.ScaleType.FIT_CENTER);root.addView(logo,new LinearLayout.LayoutParams(dp(142),dp(142)));
 TextView title=label("VIROX FF",30,Color.WHITE,true);title.setLetterSpacing(.12f);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-2,-2);p.topMargin=dp(14);root.addView(title,p);
 TextView sub=label("WELCOME BACK",12,mint,true);sub.setLetterSpacing(.18f);p=new LinearLayout.LayoutParams(-2,-2);p.topMargin=dp(8);root.addView(sub,p);
 EditText key=new EditText(this);key.setSingleLine(true);key.setHint("Enter your access key");key.setHintTextColor(Color.rgb(125,137,150));key.setTextColor(Color.WHITE);key.setPadding(dp(16),0,dp(16),0);key.setBackground(shape(panel,Color.rgb(48,62,72)));p=new LinearLayout.LayoutParams(-1,dp(56));p.topMargin=dp(36);root.addView(key,p);
 Button login=new Button(this);login.setText("CONTINUE");login.setTextColor(bg);login.setAllCaps(false);login.setTypeface(Typeface.DEFAULT,Typeface.BOLD);login.setBackground(shape(mint,0));p=new LinearLayout.LayoutParams(-1,dp(54));p.topMargin=dp(14);root.addView(login,p);
 TextView note=label("Secure access • VIROX FF",11,Color.rgb(120,130,140),false);p=new LinearLayout.LayoutParams(-2,-2);p.topMargin=dp(24);root.addView(note,p);
 login.setOnClickListener(v->{if(key.getText().toString().trim().isEmpty()){key.setError("Enter access key");return;}((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(key.getWindowToken(),0);Toast.makeText(this,"Demo UI only: connect a verified key service to enable authentication.",Toast.LENGTH_LONG).show();});setContentView(root);}
}
