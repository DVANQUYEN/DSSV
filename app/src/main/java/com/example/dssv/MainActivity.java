package com.example.dssv;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainActivity extends AppCompatActivity {
    ArrayList<Student> ds = new ArrayList<>();
    ArrayList<Student> show = new ArrayList<>();
    ArrayAdapter<Student> adapter;

    ListView lv;
    Button btnSort, btnTop, btnAvg, btnAdd;
    TextView tvAvg;
    EditText edtHoTen, edtMa, edtDiem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lv = findViewById(R.id.lv);
        btnSort = findViewById(R.id.btnSort);
        btnTop = findViewById(R.id.btnTop);
        btnAvg = findViewById(R.id.btnAvg);
        btnAdd = findViewById(R.id.btnAdd);
        tvAvg = findViewById(R.id.tvAvg);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtMa = findViewById(R.id.edtMa);
        edtDiem = findViewById(R.id.edtDiem);

        ds.add(new Student("Đào Văn A","SV001",14.5));
        ds.add(new Student("Đào Văn B","SV002",16.0));
        ds.add(new Student("Đào Văn C","SV003",18.5));
        ds.add(new Student("Đào Văn D","SV004",19.0));
        ds.add(new Student("Đào Văn E","SV005",13.0));
        ds.add(new Student("Đào Văn F","SV006",17.5));
        ds.add(new Student("Đào Văn G","SV007",20.0));
        ds.add(new Student("Đào Văn H","SV008",12.0));
        ds.add(new Student("Đào Văn I","SV009",15.0));
        ds.add(new Student("Đào Văn J","SV010",18.5));
        ds.add(new Student("Đào Văn K","SV011",9.5));
        ds.add(new Student("Đào Văn L","SV012",21.0));
        ds.add(new Student("Đào Văn M","SV013",10.0));
        ds.add(new Student("Đào Văn N","SV014",22.0));
        ds.add(new Student("Đào Văn O","SV015",13.5));
        ds.add(new Student("Đào Văn P","SV016",19.0));
        ds.add(new Student("Đào Văn Q","SV017",22.0));
        ds.add(new Student("Đào Văn R","SV018",16.5));
        ds.add(new Student("Đào Văn S","SV019",11.0));
        ds.add(new Student("Đào Văn T","SV020",20.0));

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, show);
        lv.setAdapter(adapter);
        lv.setVisibility(View.GONE);

        btnSort.setOnClickListener(v -> {
            ArrayList<Student> copy = new ArrayList<>(ds);
            Collections.sort(copy, new Comparator<Student>() {
                @Override public int compare(Student a, Student b) {
                    String la = lastName(a.hoTen);
                    String lb = lastName(b.hoTen);
                    int c = la.compareToIgnoreCase(lb);
                    return (c != 0) ? c : a.hoTen.compareToIgnoreCase(b.hoTen);
                }
            });
            showList(copy);
        });

        btnTop.setOnClickListener(v -> {
            if (ds.isEmpty()) return;
            double max = ds.get(0).diem;
            for (int i = 1; i < ds.size(); i++) if (ds.get(i).diem > max) max = ds.get(i).diem;
            ArrayList<Student> top = new ArrayList<>();
            for (Student s : ds) if (s.diem == max) top.add(s);
            showList(top);
        });

        btnAvg.setOnClickListener(v -> {
            if (ds.isEmpty()) return;
            double sum = 0;
            for (Student s : ds) sum += s.diem;
            double avg = sum / ds.size();
            tvAvg.setText(String.format("Điểm trung bình: %.2f", avg));
            hideList();
        });

        btnAdd.setOnClickListener(v -> {
            String ten = edtHoTen.getText().toString().trim();
            String ma = edtMa.getText().toString().trim();
            String dStr = edtDiem.getText().toString().trim().replace(',', '.');
            if (ten.isEmpty() || ma.isEmpty() || dStr.isEmpty()) return;
            double d;
            try { d = Double.parseDouble(dStr); } catch (Exception e) { d = 0; }
            ds.add(new Student(ten, ma, d));
            edtHoTen.setText(""); edtMa.setText(""); edtDiem.setText("");
            hideList();
        });
    }

    static String lastName(String s) {
        int i = (s == null) ? -1 : s.trim().lastIndexOf(' ');
        return (i >= 0) ? s.trim().substring(i + 1) : (s == null ? "" : s.trim());
    }

    void showList(ArrayList<Student> source) {
        show.clear(); show.addAll(source);
        adapter.notifyDataSetChanged();
        lv.setVisibility(View.VISIBLE);
    }

    void hideList() {
        show.clear(); adapter.notifyDataSetChanged();
        lv.setVisibility(View.GONE);
    }
}
