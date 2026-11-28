package org.pythonmaze.app;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface; import android.view.*; import android.widget.*; import com.chaquo.python.*; import com.chaquo.python.android.AndroidPlatform; import java.util.Random;
public class MainActivity extends Activity {
 LinearLayout root; TextView question, feedback, progress, output; EditText answer, code; int current=-1; boolean solved=false; android.content.SharedPreferences prefs;
 String[][] tasks={
 {"Predict the output","print([10,20,30,40][-2])","30","Negative indices count from the end."},
 {"Predict the output","print(list(range(2,7,2)))","[2,4,6]","The stop value is excluded."},
 {"Debugging","Which method adds an item to a list?","append","Use items.append(value)."},
 {"Predict the output","print(7 // 2)","3","Floor division rounds down."},
 {"Data science","What is the mean of 2, 4, 6, 8?","5","Sum divided by count."},
 {"Predict the output","print('python'[1:4])","yth","Slice stop is excluded."},
 {"Predict the output","print(len(set([1,1,2,3])))","3","Sets remove duplicates."},
 {"Debugging","What keyword begins an exception handler?","except","Use try and except."},
 {"Predict the output","print(sum([2,3,5]))","10","sum adds numeric elements."},
 {"Data science","What is the median of 1, 3, 9?","3","The middle sorted value."},
 {"Predict the output","print(2 ** 3)","8","Double star means exponentiation."},
 {"Predict the output","print(bool([]))","False","Empty containers are false."},
 {"Predict the output","print([x*x for x in range(3)])","[0,1,4]","List comprehension transforms each item."},
 {"Debugging","Which keyword defines a function?","def","Use def name():."},
 {"Data science","What is the range of 3, 7, 10?","7","Maximum minus minimum."}};
 void expandTasks(){java.util.ArrayList<String[]> all=new java.util.ArrayList<>(java.util.Arrays.asList(tasks));for(int i=1;i<=57;i++){int a=i+2,b=i%7+2;all.add(new String[]{"Arithmetic","print("+a+" // "+b+")",""+(a/b),"Floor division gives the integer quotient."});all.add(new String[]{"Lists","print(["+a+", "+(a+1)+", "+(a+2)+"][-2])",""+(a+1),"Negative indices count from the end."});all.add(new String[]{"Loops","print(sum(range("+i+")))",""+(i*(i-1)/2),"range excludes its stop value."});all.add(new String[]{"Data science","Mean of "+a+", "+(a+2)+", "+(a+4)+"?",""+(a+2),"Sum divided by count."});all.add(new String[]{"Slicing","print(list(range("+a+"))[::"+b+"]) ",slice(a,b),"The third slice parameter is the step."});}tasks=all.toArray(new String[0][]);}
 String slice(int a,int b){java.util.ArrayList<Integer> l=new java.util.ArrayList<>();for(int i=0;i<a;i+=b)l.add(i);return l.toString();}
 public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("progress",0); expandTasks(); if(!Python.isStarted()) Python.start(new AndroidPlatform(this)); home();}
 void base(){ScrollView scroll=new ScrollView(this); root=new LinearLayout(this); root.setOrientation(1); root.setPadding(32,64,32,48); root.setBackgroundColor(Color.rgb(16,24,39)); scroll.addView(root); setContentView(scroll);}
 TextView label(String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.WHITE);t.setPadding(0,12,0,12);root.addView(t);return t;}
 Button button(String s,Runnable r){Button b=new Button(this);b.setText(s);root.addView(b);b.setOnClickListener(v->r.run());return b;}
 EditText field(String s){EditText e=new EditText(this);e.setTextColor(Color.WHITE);e.setHintTextColor(Color.LTGRAY);e.setHint(s);root.addView(e);return e;}
 void home(){base();label("Python Maze",32);label("Learn. Experiment. Repeat.",17);progress=label("",16);question=label("",20);answer=field("Your answer");answer.setSingleLine(true);feedback=label("",16);button("Check answer",()->check());button("Show explanation",()->feedback.setText(tasks[current][3]+" Answer: "+tasks[current][2]));button("Random challenge",()->next());button("Python playground",()->playground());next();}
 void next(){java.util.ArrayList<Integer> pool=new java.util.ArrayList<>(); for(int i=0;i<tasks.length;i++)if(!prefs.getBoolean("seen"+i,false)&&(prefs.getBoolean("revision",false)||!prefs.getBoolean("done"+i,false)))pool.add(i); if(pool.isEmpty()){android.content.SharedPreferences.Editor e=prefs.edit();for(int i=0;i<tasks.length;i++){e.remove("seen"+i);if(i!=current)pool.add(i);}e.putBoolean("revision",true).apply();} int n=pool.get(new Random().nextInt(pool.size()));prefs.edit().putBoolean("seen"+n,true).apply();current=n;solved=false;question.setText(tasks[n][0]+"\n\n"+tasks[n][1]);answer.setText("");feedback.setText("");update();}
 void update(){int total=0;for(int i=0;i<tasks.length;i++)if(prefs.getBoolean("done"+i,false))total++;progress.setText("Unique challenges completed: "+total+" / "+tasks.length);}
 String norm(String s){return s.replaceAll("\\s+","").toLowerCase(java.util.Locale.ROOT);}
 void check(){if(norm(answer.getText().toString()).equals(norm(tasks[current][2]))){feedback.setText("Correct! "+tasks[current][3]);prefs.edit().putBoolean("done"+current,true).apply();solved=true;update();}else feedback.setText("Try again. "+tasks[current][3]);}
 void playground(){base();label("Python playground",26);label("Run your own Python 3.11 code. Use trusted code only; input() is not supported.",15);code=field("Python code");code.setTypeface(Typeface.MONOSPACE);code.setGravity(Gravity.TOP);code.setMinLines(8);code.setText("for i in range(5):\n    print(i * i)");final Button[] run=new Button[1];run[0]=button("Run code",()->{String src=code.getText().toString();run[0].setEnabled(false);output.setText("Running...");new Thread(()->{String result;try{result=Python.getInstance().getModule("runner").callAttr("run",src).toString();}catch(Exception e){result=e.toString();}final String msg=result;runOnUiThread(()->{output.setText(msg);run[0].setEnabled(true);});}).start();});output=label("",16);output.setTypeface(Typeface.MONOSPACE);button("Back to challenges",()->home());}
}