package kr.ac.inhatc.cs.a202604102;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    //1. 디자인된 UI 컴포넌트를 관리할 객체 변수 선언
    Button button;
    Button button2;
    Button button3;
    Button button4;
    ArrayList<String> selectedList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 2.UI 관리용 객체 변수에 UI 컴포넌트를 연결시켜야 한다.
        button = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);



        // 3.UI 컴포넌트에서 발생하는 이벤트 핸들링(처리)
        //              이벤트 핸드로 작성
        button.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) { // v는 클릭이벤트가 발생한 정보
                // 대화상자 만들어서 대화상자 보관하기
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("제목");
                builder.setMessage("내용");
                //builder.show();

                AlertDialog dialog = builder.create();
                dialog.show();
                //dialog.dismiss(); //해제 - 보이는 dialog를 화면에서 없앤다.
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                // AlertDialog.Builder()의 매개변수 값은 Dialog가 표시될 액티비티의 포인터
                builder.setTitle("제목");
                builder.setMessage("내용");
                //builder.setPositiveButton("확인", null);
                // 첫 번째 매개변수는 버튼에 표시할 문자열
                // 두 번째 매개변수는 버튼에서 발생하는 클릭 이벤트 처리 내용
                builder.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // 첫 번째 매개변수는 클릭 이벤트가 발생한 대화상자 정보
                        // 두 번째 매개변수는 클릭 이벤트가 발생한 버튼(?)
                        //Log.d("MyCheck", "Positive 버튼 클릭 " + which);
                        UserDefinedMethod(which); //사용자 정의 매서드
                    }
                });
                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        //Log.d("MyCheck", "Negative 버튼 클릭 " + which);
                        UserDefinedMethod(which);
                    }
                });
                builder.setNeutralButton("더보기", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        //Log.d("MyCheck", "Neutral 버튼 클릭 " + which);
                        UserDefinedMethod(which);
                    }
                });

                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

        // 대화상자에서 선택 목록을 보려면, 먼저 목록을 정의해야 한다.
        // 목록을 정의하는 방법 : 1. res > values > string
        //                    2. String[] list; //String 배열을 이용
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // selectedList 초기화
                selectedList.clear();
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("제목");
                // 내용 - 선택 목록 표시
                //     리소스에서 목록 정보를 가져와야 한다.
                String[] list = getResources().getStringArray(R.array.list);
                //      목록 정보를 이용해서 checkbox를 만들기
                builder.setMultiChoiceItems(list, null, new DialogInterface.OnMultiChoiceClickListener() {
                    // 첫 번째 매개변수는 체크박스에 표시할 목록 데이터 배열
                    // 두 번째 매개변수는 초기 선택을 설정한다. null은 초기 선택 설정은 없다.
                    // 세 번째 매개변수는 dialog의 체크박스에서 발생하는 클릭 이벤트 처리를 위한 데이터
                    @Override
                    public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                        // 처 번째 매개변수는 클릭 이벤트가 발생한 dialog 정보
                        // 두 번째 매개변수는 체크 박스 항목의 순번
                        // 세 번째 매개변수는 체크 박스의 선택여부
                        if(isChecked) {
                            // 체크 된 것 stringArray[which]
                            selectedList.add(list[which]);
                        } else {
                            // un체크 된 것 stringArray[which]
                            selectedList.remove(list[which]);
                        }
                    }
                });
                builder.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        StringBuilder result = new StringBuilder();
                        for( String item: selectedList) {
                            result.append(item).append(" ");
                        }
                        Log.d("MyCheck", "선택한 결과는" + result);
                        Toast.makeText(MainActivity.this, result, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedList.clear();
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("하나만 선택하세요");
                // 목록을 가져와서, 가졍ㄴ 목록을 대화상자에 붙여야 한다.
                String[] list = getResources().getStringArray(R.array.list);
                builder.setSingleChoiceItems(list, 0, new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        selectedList.clear();
                        selectedList.add(list[which]);


                    }
                });
                builder.setNegativeButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(MainActivity.this, selectedList.get(0), Toast.LENGTH_SHORT).show();
                    }
                });
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

        } // end of OnCreate()

        private void UserDefinedMethod ( int which){
            // 대화상자에서 선택할 수 있는 3가지 버튼에 대한 클릭 이벤트를 처리한다.
            switch (which) {
                case -1: // Positive
                    Log.d("MyCheck", "Positive 버튼 클릭");
                    break;
                case -2: // Negative
                    Log.d("MyCheck", "Negative 버튼 클릭");
                    break;
                case -3: // Neutral
                    Log.d("MyCheck", "Neutral 버튼 클릭");
                    break;
                default:
                    Log.d("MyCheck", "어떤 버튼인지 인식할 수 없다.");


            }
        }
    }



