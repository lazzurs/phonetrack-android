package net.eneiluj.nextcloud.phonetrack.android.fragment;

import static org.junit.Assert.assertEquals;
import static org.robolectric.Shadows.shadowOf;

import android.content.Intent;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.widget.TextView;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import net.eneiluj.nextcloud.phonetrack.R;
import net.eneiluj.nextcloud.phonetrack.android.activity.AboutActivity;
import net.eneiluj.nextcloud.phonetrack.android.fragment.about.AboutFragmentContributingTab;
import net.eneiluj.nextcloud.phonetrack.android.fragment.about.AboutFragmentLicenseTab;

import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

@RunWith(AndroidJUnit4.class)
public class AboutForkLinksTest {

    private static final String SOURCE = "https://github.com/lazzurs/phonetrack-android";
    private ActivityController<AboutActivity> controller;

    @After
    public void tearDown() {
        if (controller != null) {
            controller.destroy();
        }
    }

    private static URLSpan[] links(TextView view) {
        Spanned text = (Spanned) view.getText();
        return text.getSpans(0, text.length(), URLSpan.class);
    }

    private void assertForkLinks() {
        controller = Robolectric.buildActivity(AboutActivity.class).setup();
        AboutFragmentContributingTab contributing = new AboutFragmentContributingTab();
        controller.get().getSupportFragmentManager().beginTransaction()
                .add(android.R.id.content, contributing).commitNow();

        URLSpan[] sourceLinks = links(contributing.requireView().findViewById(R.id.about_source));
        assertEquals(2, sourceLinks.length);
        assertEquals(SOURCE, sourceLinks[0].getURL());
        assertEquals("https://gitlab.com/eneiluj/phonetrack-android", sourceLinks[1].getURL());
        URLSpan[] issueLinks = links(contributing.requireView().findViewById(R.id.about_issues));
        assertEquals(1, issueLinks.length);
        assertEquals(SOURCE + "/issues", issueLinks[0].getURL());

        AboutFragmentLicenseTab license = new AboutFragmentLicenseTab();
        controller.get().getSupportFragmentManager().beginTransaction()
                .add(android.R.id.content, license).commitNow();
        license.requireView().findViewById(R.id.about_app_license_button).performClick();
        Intent intent = shadowOf(controller.get()).getNextStartedActivity();
        assertEquals(Intent.ACTION_VIEW, intent.getAction());
        assertEquals(SOURCE + "/blob/main/LICENSE", intent.getDataString());
    }

    @Test
    public void linksToThisFork() {
        assertForkLinks();
    }

    @Test
    @Config(qualifiers = "de-rDE")
    public void linksToThisForkInGerman() {
        assertForkLinks();
    }
}
