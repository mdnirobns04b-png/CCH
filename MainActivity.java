package com.cch.cybercommandhub;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
 int bg=Color.rgb(7,19,33), card=Color.rgb(17,39,61), cyan=Color.rgb(66,217,255), muted=Color.rgb(169,190,207);
 int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+.5f);}
 GradientDrawable shape(int c){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(dp(18));return d;}
 TextView txt(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
 LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(dp(18),dp(18),dp(18),dp(28));l.setBackgroundColor(bg);return l;}
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);home();}
 void module(LinearLayout root,String title,String sub,String detail){
  LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(dp(16),dp(15),dp(16),dp(15));c.setBackground(shape(card));
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,dp(6),0,dp(6));root.addView(c,p);
  c.addView(txt(title,17,Color.WHITE,true));TextView s=txt(sub,13,muted,false);LinearLayout.LayoutParams q=new LinearLayout.LayoutParams(-1,-2);q.topMargin=dp(5);c.addView(s,q);
  c.setClickable(true);c.setFocusable(true);c.setOnClickListener(v->details(title,sub,detail));
 }
 void home(){
  ScrollView sc=new ScrollView(this);sc.setFillViewport(true);LinearLayout root=col();sc.addView(root);
  root.addView(txt("⬡  CCH",34,cyan,true));root.addView(txt("CYBER COMMAND HUB",12,Color.WHITE,true));
  TextView h=txt("Learn  •  Test  •  Defend",21,Color.WHITE,true);LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.topMargin=dp(24);root.addView(h,hp);
  root.addView(txt("Personal cybersecurity learning and defense guide",13,muted,false));
  TextView status=txt("●  OFFLINE LEARNING DASHBOARD",12,Color.rgb(94,226,177),true);LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=dp(20);sp.bottomMargin=dp(8);root.addView(status,sp);
  module(root,"Android Security","Permissions, updates and device protection","Review app permissions, Android updates, screen lock and Play Protect. This guide does not secretly inspect or control a device.");
  module(root,"Wi-Fi Security","Secure your own router and authorized lab networks","Learn WPA2/WPA3, router updates, guest networks, WPS risks and strong passphrases. Test only with the owner's permission.");
  module(root,"Network Basics","IP address, gateway, DNS and safe device inventory","Understand private IP addresses, routers, DNS and network devices. Practice on your own network or a lab you control.");
  module(root,"Password Security","Strong passphrases and multi-factor authentication","Use unique passwords and a reputable password manager. Never collect or store another person's password.");
  module(root,"CCTV Security","Protect your own cameras and recorder","Change default credentials, update firmware, disable unused remote access and review account access.");
  module(root,"Phishing Awareness","Recognize suspicious messages and links","Check urgency, misspelled domains, attachments and requests for verification codes. Verify through official channels.");
  module(root,"Incident Response","What to do if a phone or account may be compromised","From a trusted device, change affected passwords, revoke unknown sessions, enable MFA and update software.");
  module(root,"Lost Phone Recovery","Use official account-based recovery tools","A phone model alone cannot reveal live location. Use the owner's signed-in Google or manufacturer account.");
  module(root,"Practice Lab","Safe simulations and guided exercises","Practice with sample logs and intentionally vulnerable labs. No credential theft, covert access or unauthorized control.");
  TextView f=txt("CCH v1.0.0 • For devices and networks you own or are authorized to assess.",11,muted,false);LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,-2);fp.topMargin=dp(18);root.addView(f,fp);
  setContentView(sc);
 }
 void details(String title,String sub,String body){
  LinearLayout root=col();TextView back=txt("‹  BACK",16,cyan,true);back.setPadding(0,0,0,dp(22));back.setOnClickListener(v->home());root.addView(back);
  root.addView(txt(title,25,Color.WHITE,true));TextView s=txt(sub,13,cyan,false);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=dp(8);p.bottomMargin=dp(18);root.addView(s,p);
  TextView b=txt(body,16,Color.WHITE,false);b.setPadding(dp(16),dp(18),dp(16),dp(18));b.setBackground(shape(card));root.addView(b);setContentView(root);
 }
}
