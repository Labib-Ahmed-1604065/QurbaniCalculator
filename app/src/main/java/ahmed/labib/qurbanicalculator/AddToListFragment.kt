package ahmed.labib.qurbanicalculator

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.DialogFragment
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore

//import android.widget.TextView

// to_do? Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
//private const val ARG_PARAM1 = "param1"
//private const val ARG_PARAM2 = "param2"

/**
 * A simple [DialogFragment] subclass.
 * Use the AddToListFragment.newInstance factory method to //DialogFragment doesn't have newInstance
 * create an instance of this fragment.
 */
class AddToListFragment : DialogFragment() {
    // TO_DO: Rename and change types of parameters
    //private var param1: String? = null
    //private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /*arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }*/
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val inflatedView=inflater.inflate(R.layout.fragment_add_to_list, container, false)
        val textInput=inflatedView.findViewById<EditText>(R.id.popup_input)
        val okButton=inflatedView.findViewById<Button>(R.id.popup_submit_button)
        val cancelButton=inflatedView.findViewById<Button>(R.id.popup_cancel_button)
        okButton.setOnClickListener {
            val listInputName:String=textInput.text.toString().trim()
            val timestamp = Timestamp.now()
            val db = FirebaseFirestore.getInstance()
            val data=hashMapOf(
                "Calculation Name" to listInputName,
                "Date" to timestamp,
            )
            db.collection("list_of_calculations")
                .add(data)
                .addOnSuccessListener { Log.v("popup", "data sent") }
                .addOnFailureListener { error-> Log.v("popup", error.message.toString()) }
            dialog?.dismiss()
        }
        cancelButton.setOnClickListener { dialog?.dismiss() }

        return inflatedView
    }

    override fun onStart() {
        super.onStart()
        dialog?.setCanceledOnTouchOutside(true)
    }

    /*companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment AddToListFragment.
         */
        // TO_DO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            AddToListFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }*/
}