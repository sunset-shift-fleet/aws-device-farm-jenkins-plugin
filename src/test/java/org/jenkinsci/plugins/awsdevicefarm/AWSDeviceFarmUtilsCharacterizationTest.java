package org.jenkinsci.plugins.awsdevicefarm;

import hudson.model.FreeStyleProject;
import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;
import org.jvnet.hudson.test.JenkinsRule;

/**
 * Characterization tests for AWSDeviceFarmUtils, AWSDeviceFarmUploadType and AWSDeviceFarmException.
 */
public class AWSDeviceFarmUtilsCharacterizationTest {

    @Rule
    public JenkinsRule j = new JenkinsRule();

    private static final String ARN = "arn:aws:devicefarm:us-west-2:123456789012:run:proj-id/run-id";

    @Test
    public void arnParsing() {
        Assert.assertArrayEquals(new String[]{"proj-id", "run-id"}, AWSDeviceFarmUtils.splitRunArn(ARN));
        Assert.assertEquals("proj-id", AWSDeviceFarmUtils.getProjectIdFromArn(ARN));
        Assert.assertEquals("run-id", AWSDeviceFarmUtils.getRunIdFromArn(ARN));
        Assert.assertEquals("https://console.aws.amazon.com/devicefarm/home?#/projects/proj-id/runs/run-id",
                AWSDeviceFarmUtils.getRunUrlFromArn(ARN));
    }

    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void shortArnThrows() {
        AWSDeviceFarmUtils.splitRunArn("a:b:c");
    }

    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void arnWithoutSlashThrowsOnRunId() {
        AWSDeviceFarmUtils.getRunIdFromArn("a:b:c:d:e:f:onlyproject");
    }

    @Test(expected = NullPointerException.class)
    public void nullArnThrows() {
        AWSDeviceFarmUtils.splitRunArn(null);
    }

    @Test
    public void projectWithoutBuilds() throws Exception {
        FreeStyleProject p = j.createFreeStyleProject();
        Assert.assertNull(AWSDeviceFarmUtils.previousAWSDeviceFarmBuild(p));
        Assert.assertNull(AWSDeviceFarmUtils.previousAWSDeviceFarmBuildAction(p));
        Assert.assertTrue(AWSDeviceFarmUtils.previousAWSDeviceFarmBuilds(p).isEmpty());
        Assert.assertNull(AWSDeviceFarmUtils.previousAWSDeviceFarmBuildResult(p));
    }

    @Test
    public void projectWithBuildWithoutAction() throws Exception {
        FreeStyleProject p = j.createFreeStyleProject();
        j.buildAndAssertSuccess(p);
        Assert.assertNull(AWSDeviceFarmUtils.previousAWSDeviceFarmBuild(p));
        Assert.assertNull(AWSDeviceFarmUtils.previousAWSDeviceFarmBuildAction(p));
        Assert.assertTrue(AWSDeviceFarmUtils.previousAWSDeviceFarmBuilds(p).isEmpty());
        Assert.assertNull(AWSDeviceFarmUtils.previousAWSDeviceFarmBuildResult(p));
    }

    @Test
    public void uploadTypeStringsAndLookup() {
        Assert.assertEquals("ANDROID_APP", AWSDeviceFarmUploadType.ANDROID_APP.toString());
        Assert.assertEquals("APPIUM_JAVA_TESTNG_TEST_PACKAGE", AWSDeviceFarmUploadType.APPIUM_JAVA_TESTNG.toString());
        Assert.assertEquals("XCTEST_UI_TEST_PACKAGE", AWSDeviceFarmUploadType.XCTEST_UI.toString());
        Assert.assertEquals("EXTERNAL_DATA", AWSDeviceFarmUploadType.EXTERNAL_DATA.toString());
        Assert.assertEquals(19, AWSDeviceFarmUploadType.values().length);
        for (AWSDeviceFarmUploadType t : AWSDeviceFarmUploadType.values()) {
            Assert.assertSame(t, AWSDeviceFarmUploadType.get(t.toString()));
        }
        // Lookup is by the string value, not the enum name.
        Assert.assertNull(AWSDeviceFarmUploadType.get("APPIUM_JAVA_TESTNG"));
        Assert.assertNull(AWSDeviceFarmUploadType.get(null));
        Assert.assertNull(AWSDeviceFarmUploadType.get("nope"));
    }

    @Test
    public void exceptionKeepsMessage() {
        AWSDeviceFarmException e = new AWSDeviceFarmException("boom");
        Assert.assertEquals("boom", e.getMessage());
        Assert.assertNull(e.getCause());
    }
}
