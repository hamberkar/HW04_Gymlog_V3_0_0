package com.example.hw04_gymlog_v300;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.contrib.RecyclerViewActions.scrollTo;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.example.hw04_gymlog_v300.database.AppDatabase;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class AppEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> mActivityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void clearDatabase() {
        Context context = ApplicationProvider.getApplicationContext();
        AppDatabase.getDatabase(context).clearAllTables();
    }

    @Test
    public void loginAddLogAndVerify() {
        onView(withId(R.id.username_login_edit_text)).perform(typeText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.password_login_edit_text)).perform(typeText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.login_button)).perform(click());

        String exercise = "Espresso Test";
        onView(withId(R.id.exercise_input_edit_text)).perform(typeText(exercise), closeSoftKeyboard());
        onView(withId(R.id.weight_input_edit_text)).perform(typeText("150"), closeSoftKeyboard());
        onView(withId(R.id.rep_input_edit_text)).perform(typeText("5"), closeSoftKeyboard());
        onView(withId(R.id.log_button)).perform(click());

        openActionBarOverflowOrOptionsMenu(InstrumentationRegistry.getInstrumentation().getTargetContext());
        onView(withText("admin1")).perform(click());
        onView(withText("Log Out")).perform(click());

        onView(withId(R.id.username_login_edit_text)).perform(typeText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.password_login_edit_text)).perform(typeText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.login_button)).perform(click());

        onView(withId(R.id.log_display_recycler_view))
                .perform(scrollTo(hasDescendant(withText(exercise))));

        onView(withText(exercise)).check(matches(isDisplayed()));
    }
}