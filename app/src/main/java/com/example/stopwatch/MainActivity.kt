package com.example.stopwatch

import android.app.AlertDialog
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    /*var ctr=0
    val handler = Handler(Looper.getMainLooper())
   /*var tv1=findViewById<TextView>(R.id.textView)
   var startbut=findViewById<Button>(R.id.startButton)
   var stopbut=findViewById<Button>(R.id.resetButton)*/
    val updatetime: Runnable = object : Runnable {
       override fun run() {
           ctr++
           var help1=(ctr%60)
           var help2=(ctr/60)
           var stringhelp=""
           if(help2<10){
               stringhelp+='0'
               stringhelp+=help2.toString()
           }
           else{
               stringhelp+=help2.toString()
           }
           if(help1<10){
               stringhelp+='0'
               stringhelp+=help1.toString()
           }
           else{
               stringhelp+=help1.toString()
           }






           //color = colors[(colors.indexOf(color) + 1) % colors.size]
           //window.decorView.setBackgroundColor(color)
           handler.postDelayed(this, 1000)
       }
   }*/


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        var tv1=findViewById<TextView>(R.id.textView)
        var startbut=findViewById<Button>(R.id.startButton)
        var stopbut=findViewById<Button>(R.id.resetButton)
        var progbar=findViewById<ProgressBar>(R.id.progressBar)
        var setbut=findViewById<Button>(R.id.settingsButton)
        val CHANNEL_ID = "org.hyperskill"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Remainder"
            val descriptionText = "Notification Remainder"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            // Register the channel with the system
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)


        }
        val notificationBuilder = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_name)
            .setContentTitle("Notification")
            .setContentText("Time Exceeded")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOnlyAlertOnce(true)




        var notification = notificationBuilder.build()
        //notification.flags=Notification.FLAG_INSISTENT | Notification.FLAG_ONLY_ALERT_ONCE
        notification.flags=notification.flags or Notification.FLAG_INSISTENT
        var notificationManager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager




        //notificationBuilder.flags = Notification.FLAG_INSISTENT
        /*progbar.getIndeterminateDrawable().setColorFilter(
            Color.RED, android.graphics.PorterDuff.Mode.SRC_IN)*/
        //MyDrawableCompat.setColorFilter(progbar.getIndeterminateDrawable(), Color.RED);
        //progbar.progressTintList = ColorStateList.valueOf(Color.RED)
        progbar.setIndeterminateTintList(ColorStateList.valueOf(Color.RED))


        var ctr=0
        val handler = Handler(Looper.getMainLooper())
        var flag=0
        /*var tv1=findViewById<TextView>(R.id.textView)
        var startbut=findViewById<Button>(R.id.startButton)
        var stopbut=findViewById<Button>(R.id.resetButton)*/
        var ul=0
        var oldColors =  tv1.getTextColors()
        val updatetime: Runnable = object : Runnable {
            override fun run() {


                ctr++
                var help1=(ctr%60)
                var help2=(ctr/60)
                var stringhelp=""
                if(help2<10){
                    stringhelp+='0'
                    stringhelp+=help2.toString()
                }
                else{
                    stringhelp+=help2.toString()
                }
                stringhelp+=':'
                if(help1<10){
                    stringhelp+='0'
                    stringhelp+=help1.toString()
                }
                else{
                    stringhelp+=help1.toString()
                }


                tv1.setText(stringhelp)
                if(ul!=0 && ctr>=ul){
                    tv1.setTextColor(ColorStateList.valueOf(Color.RED))
                }
                else{
                    tv1.setTextColor(oldColors)
                }
                if(ctr==ul && ul>0){


                    notificationManager.notify(393939, notification)
                }


                //color = colors[(colors.indexOf(color) + 1) % colors.size]
                //window.decorView.setBackgroundColor(color)
                if(ctr%2==0){
                    /*var colorCodeDark = Color.parseColor("#F44336");*/
                    /*progbar.getIndeterminateDrawable().setColorFilter(
                        Color.RED, android.graphics.PorterDuff.Mode.SRC_IN)*/
                    //MyDrawableCompat.setColorFilter(progbar.getIndeterminateDrawable(), Color.RED);
                    //progbar.progressTintList = ColorStateList.valueOf(Color.RED)
                    progbar.setIndeterminateTintList(ColorStateList.valueOf(Color.RED))




                }
                else{
                    /*progbar.getIndeterminateDrawable().setColorFilter(
                        Color.GREEN, android.graphics.PorterDuff.Mode.SRC_IN)*/
                    //MyDrawableCompat.setColorFilter(progbar.getIndeterminateDrawable(), Color.GREEN);
                    //progbar.IndeterminateTintList=ColorStateList.valueOf(Color.GREEN)
                    progbar.setIndeterminateTintList(ColorStateList.valueOf(Color.GREEN))
                }


                handler.postDelayed(this, 1000)
            }
        }
        startbut.setOnClickListener {
            if(flag==0){
                handler.postDelayed(updatetime, 1000)
                flag=1
                progbar.visibility= View.VISIBLE
                setbut.isEnabled=false
            }
            else{
            }
        }
        stopbut.setOnClickListener {
            if(flag==1){
                handler.removeCallbacks(updatetime)
                ctr=0
                flag=0
                tv1.setText("00:00")
                progbar.visibility=View.GONE
                setbut.isEnabled=true
                tv1.setTextColor(oldColors)


            }
            else{


            }
        }
        setbut.setOnClickListener {
            val contentview= LayoutInflater.from(this).inflate(R.layout.dialog_main,null,false)
            AlertDialog.Builder(this)
                .setTitle("Set Upper Limit in Seconds")
                .setView(contentview)
                .setPositiveButton("OK"){_,_->
                    val edittext = contentview.findViewById<EditText>(R.id.upperLimitEditText)
                    if(!TextUtils.isEmpty(edittext.getText().toString())){
                        ul=edittext.getText().toString().toInt()
                    }


                }
                .setNegativeButton("Cancel",null)
                .show()




        }








        /*
            Tests for android can not guarantee the correctness of solutions that make use of
            mutation on "static" variables to keep state. You should avoid using those.
            Consider "static" as being anything on kotlin that is transpiled to java
            into a static variable. That includes global variables and variables inside
            singletons declared with keyword object, including companion object.
            This limitation is related to the use of JUnit on tests. JUnit re-instantiate all
            instance variable for each test method, but it does not re-instantiate static variables.
            The use of static variable to hold state can lead to state from one test to spill over
            to another test and cause unexpected results.
            Using mutation on static variables to keep state
            is considered a bad practice anyway and no measure
            attempting to give support to that pattern will be made.
         */
    }
}
