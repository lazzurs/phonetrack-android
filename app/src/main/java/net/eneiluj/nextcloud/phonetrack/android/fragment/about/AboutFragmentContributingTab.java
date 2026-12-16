package net.eneiluj.nextcloud.phonetrack.android.fragment.about;

import android.os.Bundle;
//import android.support.v4.app.Fragment;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

//import butterknife.BindView;
//import butterknife.ButterKnife;
import net.eneiluj.nextcloud.phonetrack.R;
import net.eneiluj.nextcloud.phonetrack.util.SupportUtil;

public class AboutFragmentContributingTab extends Fragment {

    //@BindView(R.id.about_source)
    TextView aboutSource;
    //@BindView(R.id.about_issues)
    TextView aboutIssues;
    //@BindView(R.id.about_translate)
    TextView aboutTranslate;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_about_contribution_tab, container, false);
        aboutSource = v.findViewById(R.id.about_source);
        aboutIssues = v.findViewById(R.id.about_issues);
        aboutTranslate = v.findViewById(R.id.about_translate);
        //ButterKnife.bind(this, v);
        SupportUtil.setHtml(aboutSource, R.string.about_source_fork, getString(R.string.url_source_fork));
        SupportUtil.setHtml(aboutIssues, R.string.about_issues_fork, getString(R.string.url_issues_fork));
        SupportUtil.setHtml(aboutTranslate, R.string.about_translate_fork, getString(R.string.url_translating));
        return v;
    }
}
