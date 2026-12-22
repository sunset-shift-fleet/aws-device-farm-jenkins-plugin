package org.jenkinsci.plugins.awsdevicefarm.test;

import org.junit.Assert;
import org.junit.Test;

/**
 * Characterization tests for the builder-backed test POJOs.
 */
public class TestPojoCharacterizationTest {

    @Test
    public void testsOnlyPojosRetainValue() {
        Assert.assertEquals("t", new AppiumJavaJUnitTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumJavaTestNGTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumNodeTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumPythonTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumRubyTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumWebJavaJUnitTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumWebJavaTestNGTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumWebNodeTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumWebPythonTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new AppiumWebRubyTest.Builder().withTests("t").build().getTests());
        Assert.assertEquals("t", new UIAutomationTest.Builder().withTests("t").build().getTests());
    }

    @Test
    public void testsOnlyPojosDefaultToNull() {
        Assert.assertNull(new AppiumJavaJUnitTest.Builder().build().getTests());
        Assert.assertNull(new AppiumWebRubyTest.Builder().build().getTests());
        Assert.assertNull(new UIAutomationTest.Builder().build().getTests());
    }

    @Test
    public void builderReturnsItselfFromSetter() {
        AppiumNodeTest.Builder b = new AppiumNodeTest.Builder();
        Assert.assertSame(b, b.withTests("x"));
    }

    @Test
    public void builderIsNotSnapshotted() {
        // build() copies at call time; later builder changes do not affect built objects.
        AppiumNodeTest.Builder b = new AppiumNodeTest.Builder().withTests("one");
        AppiumNodeTest first = b.build();
        b.withTests("two");
        Assert.assertEquals("one", first.getTests());
        Assert.assertEquals("two", b.build().getTests());
    }

    @Test
    public void testsAndFilterPojos() {
        UIAutomatorTest ua = new UIAutomatorTest.Builder().withTests("t").withFilter("f").build();
        Assert.assertEquals("t", ua.getTests());
        Assert.assertEquals("f", ua.getFilter());
        XCTestTest xc = new XCTestTest.Builder().withTests("t").withFilter("f").build();
        Assert.assertEquals("t", xc.getTests());
        Assert.assertEquals("f", xc.getFilter());
        XCTestUITest xu = new XCTestUITest.Builder().withTests("t").withFilter("f").build();
        Assert.assertEquals("t", xu.getTests());
        Assert.assertEquals("f", xu.getFilter());
        Assert.assertNull(new XCTestUITest.Builder().build().getFilter());
    }

    @Test
    public void instrumentationPojo() {
        InstrumentationTest i = new InstrumentationTest.Builder().withArtifact("a").withFilter("f").build();
        Assert.assertEquals("a", i.getArtifact());
        Assert.assertEquals("f", i.getFilter());
        Assert.assertNull(new InstrumentationTest.Builder().build().getArtifact());
    }

    @Test
    public void calabashPojo() {
        CalabashTest c = new CalabashTest.Builder().withFeatures("f").withTags("t").withProfile("p").build();
        Assert.assertEquals("f", c.getFeatures());
        Assert.assertEquals("t", c.getTags());
        Assert.assertEquals("p", c.getProfile());
        Assert.assertNull(new CalabashTest.Builder().build().getProfile());
    }

    @Test
    public void builtinFuzzPojo() {
        BuiltinFuzzTest f = new BuiltinFuzzTest.Builder().withEventCount("1").withEventThrottle("2").withSeed("3").build();
        Assert.assertEquals("1", f.getEventCount());
        Assert.assertEquals("2", f.getEventThrottle());
        Assert.assertEquals("3", f.getSeed());
        Assert.assertNull(new BuiltinFuzzTest.Builder().build().getSeed());
    }

    @Test
    public void builtinExplorerPojo() {
        BuiltinExplorerTest e = new BuiltinExplorerTest.Builder().withUsername("u").withPassword("p").build();
        Assert.assertEquals("u", e.getUsername());
        Assert.assertEquals("p", e.getPassword());
        Assert.assertNull(new BuiltinExplorerTest.Builder().build().getUsername());
    }
}
