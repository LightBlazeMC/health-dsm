package com.example.healthdsm24;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;



public class backgroundWorker extends AsyncTask<String, Void, String> {

    Context context;
    //AlertDialog alertDialog;
    backgroundWorker (Context ctx) {
        context = ctx;
    }

    @Override
    protected String doInBackground(String... params) {

        //Log.e("doinbackground", "inside of doinbackground1" + params[0]);
        //Log.e("doinbackground", "inside of doinbackground2" + params[1]);
        //Log.e("doinbackground", "inside of doinbackground3" + params[2]);
        String type = params[0];
        //String login_url = "http://10.0.2.2/android_connect/send.php";

        if (type.equals("send")){
            //   String login_url = "http://10.144.127.124/android_connect/send.php";
            String login_url = "https://kunet.kingston.ac.uk/k2120853/android_connect/send.php";
            //Log.e("doinbackground", "inside if of of doinbackground");
            try {
                //Log.e("doinbackground", "inside try of doinbackground");
                String id = params[1];
                String Measurement = params[2];
                URL url = new URL(login_url);
                HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                httpURLConnection.setRequestProperty("Accept", "*/*");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                String post_data = URLEncoder.encode("id","UTF-8")+"="+URLEncoder.encode(id,"UTF-8")+"&"
                        + URLEncoder.encode("Measurement","UTF-8")+"="+URLEncoder.encode(Measurement,"UTF-8");
                bufferedWriter.write(post_data);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();

                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream,"iso-8859-1"));
                    StringBuilder resultBuilder = new StringBuilder();
                    String line;
                    while((line = bufferedReader.readLine()) != null) {
                        resultBuilder.append(line);
                    }
                    bufferedReader.close();
                    inputStream.close();
                    httpURLConnection.disconnect();

                    String resultText = resultBuilder.toString().trim();
                    if (resultText.isEmpty()) {
                        return "Measurement sent successfully";
                    }
                    return resultText;
                } else {
                    httpURLConnection.disconnect();
                    return "Error: Server returned HTTP " + responseCode;
                }

            } catch (MalformedURLException e) {
                Log.e("backgroundWorker", "Malformed URL exception", e);
                return "Error: Invalid URL";
            } catch (java.net.UnknownHostException e) {
                Log.e("backgroundWorker", "Unknown host exception", e);
                return "Error: Unable to resolve server host. Check network/DNS.";
            } catch (IOException e) {
                Log.e("backgroundWorker", "IO exception", e);
                return "Error: Connection failed (" + e.getMessage() + ")";
            }
        }
        return null;
    }

    @Override
    protected void onPreExecute() {
    }

    @Override
    protected void onPostExecute(String result) {
        if (context != null) {
            if (result != null && !result.trim().isEmpty()) {
                Toast.makeText(context.getApplicationContext(), result, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context.getApplicationContext(), "Measurement sent successfully", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onProgressUpdate(Void... values) {
        super.onProgressUpdate(values);
    }
}




