package ir.ghalebyar.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;
import android.content.res.ColorStateList;
import java.util.Locale;

public class MainActivity extends Activity {
    LinearLayout root;
    final int ink=0xFF183047, teal=0xFF087E83, pale=0xFFF1F6F7, muted=0xFF526575;
    interface Calc { String run(double[] v); }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(ink);
        getWindow().setNavigationBarColor(ink);
        build();
    }

    void build() {
        ScrollView scroll=new ScrollView(this);
        root=new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16,16,16,28);
        root.setBackgroundColor(pale);
        scroll.addView(root);

        root.addView(text("قالب‌یار",28,true,ink));
        root.addView(text("ماشین‌حساب برآورد مصالح قالب‌بندی بتن",15,false,muted));
        note("روش استفاده","ابعاد را بر حسب متر وارد کن. برنامه مساحت قالب، تعداد تقریبی ورق و مقادیر برآوردی را حساب می‌کند. ابعاد ورق و درصد پرت قابل تغییر است.");

        section("۱. محاسبه ورق و سطح قالب");
        calculator("قالب ستون — چهار وجه",
            new String[]{"ارتفاع ستون (متر)","عرض ستون (متر)","طول ستون (متر)","طول ورق (متر)","عرض ورق (متر)","درصد پرت ورق"},
            v->{double h=v[0],w=v[1],l=v[2],sa=v[3]*v[4]; if(!pos(h,w,l,sa)||v[5]<0)return err();
                double area=2*(w+l)*h; return out("مساحت چهار وجه",area,"مترمربع")+"\nتعداد ورق با پرت: "+ceil(area*(1+v[5]/100)/sa)+" عدد\nمحیط ستون: "+fmt(2*(w+l))+" متر";});

        calculator("قالب تیر — زیر و دو پهلو",
            new String[]{"طول تیر (متر)","عرض تیر (متر)","ارتفاع تیر (متر)","طول ورق (متر)","عرض ورق (متر)","درصد پرت"},
            v->{double l=v[0],w=v[1],h=v[2],sa=v[3]*v[4]; if(!pos(l,w,h,sa)||v[5]<0)return err();
                double area=l*(w+2*h); return out("سطح سه وجه تیر",area,"مترمربع")+"\nتعداد ورق با پرت: "+ceil(area*(1+v[5]/100)/sa)+" عدد\nزیر تیر: "+fmt(l*w)+" مترمربع\nدو پهلو: "+fmt(2*l*h)+" مترمربع";});

        calculator("قالب سقف — سطح زیر دال",
            new String[]{"طول سقف (متر)","عرض سقف (متر)","طول ورق (متر)","عرض ورق (متر)","درصد پرت"},
            v->{double a=v[0]*v[1],sa=v[2]*v[3]; if(!pos(v[0],v[1],sa)||v[4]<0)return err();
                return out("مساحت زیر سقف",a,"مترمربع")+"\nتعداد ورق با پرت: "+ceil(a*(1+v[4]/100)/sa)+" عدد";});

        calculator("قالب فونداسیون — چهار طرف",
            new String[]{"طول فونداسیون (متر)","عرض فونداسیون (متر)","ارتفاع قالب (متر)","طول ورق (متر)","عرض ورق (متر)","درصد پرت"},
            v->{double l=v[0],w=v[1],h=v[2],sa=v[3]*v[4]; if(!pos(l,w,h,sa)||v[5]<0)return err();
                double area=2*(l+w)*h; return out("سطح جانبی چهار طرف",area,"مترمربع")+"\nتعداد ورق با پرت: "+ceil(area*(1+v[5]/100)/sa)+" عدد";});

        section("۲. برآورد چوب، پشت‌بند و مهار");
        calculator("پشت‌بند افقی دو طرف دیوار/قالب",
            new String[]{"طول قالب (متر)","ارتفاع قالب (متر)","فاصله ردیف پشت‌بند (متر)"},
            v->{if(!pos(v[0],v[1],v[2]))return err(); int rows=(int)Math.ceil(v[1]/v[2])+1; double lm=rows*v[0]*2;
                return "تعداد ردیف در هر طرف: "+rows+"\nطول کل پشت‌بند دو طرف: "+fmt(lm)+" متر طول\nاین خروجی برآورد طول است؛ مقطع و ظرفیت چوب باید جداگانه طراحی شود.";});

        calculator("برآورد تعداد بولت در شبکه",
            new String[]{"طول قالب (متر)","ارتفاع قالب (متر)","فاصله افقی بولت (متر)","فاصله عمودی بولت (متر)"},
            v->{if(!pos(v[0],v[1],v[2],v[3]))return err(); int nx=(int)Math.ceil(v[0]/v[2])+1,ny=(int)Math.ceil(v[1]/v[3])+1;
                return "تعداد در طول: "+nx+"\nتعداد ردیف ارتفاع: "+ny+"\nتعداد تقریبی نقاط بولت: "+(nx*ny)+" عدد\nفاصله‌ها باید از طراحی قالب و فشار بتن تعیین شوند.";});

        calculator("برآورد جک زیر سقف — شبکه مستطیلی",
            new String[]{"طول محدوده (متر)","عرض محدوده (متر)","فاصله جک در طول (متر)","فاصله جک در عرض (متر)"},
            v->{if(!pos(v[0],v[1],v[2],v[3]))return err(); int nx=(int)Math.ceil(v[0]/v[2])+1,ny=(int)Math.ceil(v[1]/v[3])+1;
                return "تعداد ردیف طولی: "+ny+"\nتعداد جک در هر ردیف: "+nx+"\nتعداد تقریبی جک: "+(nx*ny)+" عدد\nفاصله و ظرفیت جک باید با بارگذاری و نقشه شمع‌بندی کنترل شود.";});

        calculator("برآورد گیره در امتداد لبه قالب",
            new String[]{"طول لبه (متر)","فاصله گیره‌ها (متر)"},
            v->{if(!pos(v[0],v[1]))return err(); int n=(int)Math.ceil(v[0]/v[1])+1;
                return "تعداد تقریبی گیره در هر لبه: "+n+" عدد\nبرای تعداد کل، تعداد لبه‌های مشابه را در نتیجه ضرب کن. فاصله واقعی تابع سیستم قالب است.";});

        section("۳. کنترل کارگاهی");
        checklist("چک‌لیست پیش از بتن‌ریزی",new String[]{
            "ابعاد داخلی، محور و تراز قالب کنترل شده است",
            "شاقولی ستون و راستای دیوار کنترل شده است",
            "درزها بسته و مسیر خروج شیره بتن کنترل شده است",
            "اتصالات، گیره‌ها، بولت‌ها و پشت‌بندها بازبینی شده‌اند",
            "جک‌ها روی بستر محکم و مهاربندی جانبی کامل است",
            "داخل قالب تمیز و نخاله خارج شده است",
            "روغن قالب به میلگرد و سطح اتصال بتن نخورده است",
            "مسیر بتن‌ریزی و ویبره بدون مانع است"
        });
        note("نکته فنی مهم","تعداد ورق‌ها بر اساس مساحت خالص و درصد پرت واردشده محاسبه می‌شود؛ برش‌بندی واقعی ممکن است تعداد را تغییر دهد. تعداد بولت، گیره، پشت‌بند و جک فقط برآورد هندسی بر اساس فاصله‌های ورودی است و ظرفیت باربری، فشار بتن تازه، کمانش، اتصالات و پایداری باید توسط فرد صلاحیت‌دار کنترل شود.");
        note("منابع","برای الزامات اجرایی و طراحی، مبحث نهم مقررات ملی ساختمان (فصل قالب‌بندی و اجزای مدفون/درزهای اجرایی) و الزامات ایمنی مبحث دوازدهم و مشخصات سازنده سیستم قالب بررسی شود. این برنامه جایگزین نقشه و محاسبات مهندسی نیست.");

        setContentView(scroll);
    }

    void calculator(String title,String[] labels,Calc calc) {
        LinearLayout box=panel(); box.addView(text(title,18,true,teal));
        EditText[] fields=new EditText[labels.length];
        for(int i=0;i<labels.length;i++){box.addView(text(labels[i],13,true,ink)); fields[i]=new EditText(this); fields[i].setSingleLine(true); fields[i].setTextSize(16); fields[i].setHint("مقدار را وارد کن"); fields[i].setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_FLAG_DECIMAL); fields[i].setGravity(Gravity.RIGHT); box.addView(fields[i]);}
        Button b=button("محاسبه"); box.addView(b);
        TextView result=text("",15,true,teal); result.setPadding(0,12,0,4); box.addView(result);
        b.setOnClickListener(view->{double[] values=new double[fields.length]; for(int i=0;i<fields.length;i++)values[i]=num(fields[i]); result.setText(calc.run(values));});
    }

    void checklist(String title,String[] items){
        LinearLayout box=panel(); box.addView(text(title,18,true,teal));
        for(String s:items){CheckBox c=new CheckBox(this);c.setText(s);c.setTextSize(14);c.setTextColor(ink);box.addView(c);}
        Button reset=button("پاک‌کردن تیک‌ها");box.addView(reset);reset.setOnClickListener(v->{for(int i=1;i<box.getChildCount()-1;i++)if(box.getChildAt(i) instanceof CheckBox)((CheckBox)box.getChildAt(i)).setChecked(false);});
    }
    void section(String s){TextView t=text(s,20,true,ink);t.setPadding(0,22,0,2);root.addView(t);}
    void note(String title,String body){LinearLayout b=panel();b.addView(text(title,17,true,teal));b.addView(text(body,14,false,ink));}
    LinearLayout panel(){LinearLayout b=new LinearLayout(this);b.setOrientation(1);b.setPadding(14,12,14,14);b.setBackgroundColor(0xFFFFFFFF);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,10,0,0);root.addView(b,p);return b;}
    TextView text(String s,int size,boolean bold,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.RIGHT);t.setTypeface(Typeface.DEFAULT,bold?Typeface.BOLD:Typeface.NORMAL);t.setPadding(0,5,0,5);return t;}
    Button button(String s){Button b=new Button(this);b.setText(s);b.setTextColor(-1);b.setBackgroundTintList(ColorStateList.valueOf(teal));return b;}
    double num(EditText e){try{return Double.parseDouble(e.getText().toString().trim().replace(',','.'));}catch(Exception ex){return 0;}}
    boolean pos(double... a){for(double x:a)if(x<=0||Double.isNaN(x)||Double.isInfinite(x))return false;return true;}
    String err(){return "لطفاً همه ابعاد را با عدد بزرگ‌تر از صفر وارد کن.";}
    int ceil(double x){return (int)Math.ceil(x);}
    String fmt(double x){return String.format(Locale.US,"%.2f",x);}
    String out(String label,double value,String unit){return label+": "+fmt(value)+" "+unit;}
}
