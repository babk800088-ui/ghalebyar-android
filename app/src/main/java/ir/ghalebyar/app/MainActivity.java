package ir.ghalebyar.app;

import android.app.*;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import android.text.InputType;
import java.util.Locale;

public class MainActivity extends Activity {
    LinearLayout root;
    int ink=0xFF183047, teal=0xFF087E83, pale=0xFFF1F6F7;
    public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(ink); getWindow().setNavigationBarColor(ink); build();}
    void build(){
        ScrollView scroll=new ScrollView(this); root=new LinearLayout(this); root.setOrientation(1); root.setPadding(18,18,18,28); root.setBackgroundColor(pale); scroll.addView(root);
        TextView head=text("قالب‌یار",28,true,ink); root.addView(head);
        root.addView(text("راهنمای اجرایی و محاسبات اولیه قالب‌بندی بتن",14,false,0xFF526575));
        card("قبل از شروع","قالب باید شکل، ابعاد و تراز بتن را حفظ کند و در برابر فشار بتن تازه، وزن تجهیزات و بارهای اجرایی پایدار بماند. اتصالات، پشت‌بندها، مهاربندی و تکیه‌گاه‌ها باید پیش از بتن‌ریزی بازبینی شوند.");
        card("۱) قالب‌بندی فونداسیون","سطح بستر را آماده و تراز کنید. ابعاد داخلی قالب، ضخامت عضو و محل بازشوها را کنترل کنید. درزها را ببندید تا شیره بتن خارج نشود. مهار قالب باید مانع بازشدن دیواره‌ها هنگام بتن‌ریزی شود.");
        card("۲) قالب‌بندی ستون","ابعاد مقطع، شاقولی بودن، تراز کف و محل کاور را کنترل کنید. گوشه‌ها را محکم ببندید. دریچه پاکسازی پایین ستون و امکان بتن‌ریزی و ویبره مناسب را در نظر بگیرید.");
        card("۳) قالب‌بندی تیر و سقف","تراز زیر تیر و سقف، خیز احتمالی، نشیمن تیرها، پایداری جک‌ها و مهاربندی جانبی را کنترل کنید. جک روی سطح سست یا آجر و بلوک ناپایدار قرار نگیرد. بارها به‌صورت ایمن منتقل شوند.");
        card("۴) کنترل پیش از بتن‌ریزی","ابعاد و تراز؛ شاقولی ستون؛ آب‌بندی درزها؛ محکم بودن گیره و بولت؛ سلامت جک و شمع؛ مهاربندی جانبی؛ تمیزی داخل قالب؛ روغن‌کاری بدون آلودگی میلگرد؛ بازبودن مسیر بتن‌ریزی و ویبره.");
        card("۵) فشار بتن تازه","فشار جانبی به سرعت بتن‌ریزی، روانی و دمای بتن، ارتفاع بتن تازه و روش تراکم وابسته است. برای تعیین فاصله بولت و پشت‌بند، از یک عدد ثابت و حدسی استفاده نکنید؛ طراحی قالب باید با بارهای واقعی و مشخصات سیستم قالب انجام شود.");
        card("۶) قالب‌برداری و شمع‌برداری","زمان بازکردن قالب تابع نوع عضو، دهانه، بارهای وارد، شرایط عمل‌آوری و کسب مقاومت کافی بتن است. بازکردن زودهنگام می‌تواند باعث ترک، خیز یا ریزش شود. برنامه قالب‌برداری باید تأیید فنی داشته باشد.");
        card("۷) نکات ایمنی","پیش از بتن‌ریزی، مسئول فنی باید پایداری کل سیستم را بررسی کند. زیر قالب‌بندی معیوب تردد نکنید؛ جک معیوب، لقمه نامطمئن و مهاربندی ناقص را اصلاح کنید. محدوده خطر را هنگام بتن‌ریزی کنترل کنید.");
        calcWeight(); calcArea(); calcProps(); calcJacks();
        card("منابع و حدود استفاده","مبحث نهم مقررات ملی ساختمان، ویرایش ۱۳۹۹، فصل دوازدهم شامل ضوابط قالب‌بندی است. الزامات ایمنی کارگاه و کار در ارتفاع باید از مبحث دوازدهم و مقررات ایمنی مربوط نیز بررسی شود. این برنامه ابزار آموزشی و برآورد اولیه است؛ جایگزین نقشه اجرایی، طراحی مهندسی قالب و تأیید مهندس مسئول نیست.");
        setContentView(scroll);
    }
    TextView text(String s,int size,boolean bold,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.RIGHT);t.setTypeface(Typeface.DEFAULT,bold?Typeface.BOLD:Typeface.NORMAL);t.setPadding(0,5,0,5);return t;}
    void card(String title,String body){LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(14,10,14,12);box.setBackgroundColor(-1); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,12,0,0);root.addView(box,p);box.addView(text(title,18,true,teal));box.addView(text(body,14,false,ink));}
    EditText field(String hint){EditText e=new EditText(this);e.setSingleLine(true);e.setTextSize(15);e.setHint(hint);e.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_FLAG_DECIMAL);e.setGravity(Gravity.RIGHT);return e;}
    void result(LinearLayout box,String s){TextView t=text(s,15,true,teal);box.addView(t);}
    void calcWeight(){
        LinearLayout b=calcCard("محاسبه‌گر وزن قالب‌بندی (برآورد مساحت)","طول (متر)","عرض (متر)"); EditText a=(EditText)b.getChildAt(2),c=(EditText)b.getChildAt(3);
        Button btn=button("محاسبه مساحت"); b.addView(btn); TextView out=text("",15,true,teal);b.addView(out);btn.setOnClickListener(v->{double x=num(a),y=num(c);out.setText(x>0&&y>0?"مساحت یک وجه: "+f(x*y)+" مترمربع":"اعداد معتبر وارد کنید");});
    }
    void calcArea(){
        LinearLayout b=calcCard("محاسبه مساحت قالب ستون","ارتفاع (متر)","محیط ستون (متر)"); EditText a=(EditText)b.getChildAt(2),c=(EditText)b.getChildAt(3);
        Button btn=button("محاسبه");b.addView(btn);TextView out=text("",15,true,teal);b.addView(out);btn.setOnClickListener(v->{double x=num(a),y=num(c);out.setText(x>0&&y>0?"مساحت جانبی قالب: "+f(x*y)+" مترمربع":"اعداد معتبر وارد کنید");});
    }
    void calcProps(){
        LinearLayout b=calcCard("محاسبه قالب‌بندی تیر","طول تیر (متر)","عرض تیر (متر)");EditText l=(EditText)b.getChildAt(2),w=(EditText)b.getChildAt(3);
        EditText h=field("ارتفاع تیر (متر)");b.addView(text("ارتفاع تیر (متر)",13,true,ink));b.addView(h);Button btn=button("محاسبه سطح قالب");b.addView(btn);TextView out=text("",15,true,teal);b.addView(out);
        btn.setOnClickListener(v->{double L=num(l),W=num(w),H=num(h);out.setText(L>0&&W>0&&H>0?"سه وجه تیر (دو پهلو و زیر): "+f(L*(2*H+W))+" مترمربع":"اعداد معتبر وارد کنید");});
    }
    void calcJacks(){
        LinearLayout b=calcCard("برآورد شبکه جک زیر سقف (شبکه مستطیلی)","طول محدوده (متر)","عرض محدوده (متر)");EditText L=(EditText)b.getChildAt(2),W=(EditText)b.getChildAt(3);
        EditText sx=field("فاصله فرضی در طول (متر)");EditText sy=field("فاصله فرضی در عرض (متر)");b.addView(text("فاصله فرضی در طول",13,true,ink));b.addView(sx);b.addView(text("فاصله فرضی در عرض",13,true,ink));b.addView(sy);
        Button btn=button("برآورد تعداد نقاط جک");b.addView(btn);TextView out=text("",15,true,teal);b.addView(out);btn.setOnClickListener(v->{double a=num(L),c=num(W),x=num(sx),y=num(sy);if(a>0&&c>0&&x>0&&y>0){int nx=(int)Math.ceil(a/x)+1,ny=(int)Math.ceil(c/y)+1;out.setText("برآورد شبکه: "+(nx*ny)+" نقطه جک ("+nx+" × "+ny+"). فاصله‌ها فقط ورودی فرضی‌اند و باید با طراحی باربری قالب کنترل شوند.");}else out.setText("اعداد معتبر وارد کنید");});
    }
    LinearLayout calcCard(String title,String h1,String h2){LinearLayout b=new LinearLayout(this);b.setOrientation(1);b.setPadding(14,10,14,12);b.setBackgroundColor(-1);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,12,0,0);root.addView(b,p);b.addView(text(title,18,true,teal));b.addView(text(h1,13,true,ink));b.addView(field(h1));b.addView(text(h2,13,true,ink));b.addView(field(h2));return b;}
    Button button(String s){Button b=new Button(this);b.setText(s);b.setTextColor(-1);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(teal));return b;}
    double num(EditText e){try{return Double.parseDouble(e.getText().toString().replace(',','.'));}catch(Exception ex){return 0;}}
    String f(double x){return String.format(Locale.US,"%.2f",x);}
}
