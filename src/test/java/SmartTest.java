import org.junit.jupiter.api.*;
import org.openqa.selenium.Keys;
import static org.junit.jupiter.api.Assertions.*;

class SmartTest extends Browser {
    String route() { return "/smart-system/"; }
    @BeforeAll void workspace() { click(".tour-exit:not(.tour-center)"); }

    @Test void ss01() {
        expect("Living Room opens", () -> el("#room-picker-label").getText().equals("Living Room"));
        assertTrue(el("#parida-signin").isDisplayed());
        assertTrue(el("#parida-register").isDisplayed());
    }
    @Test void ss02() {
        click("#rail-expand-toggle");
        assertTrue(attr("#rail-expand-toggle","aria-expanded","true"));
        click("#rail-expand-toggle");
        assertTrue(attr("#rail-expand-toggle","aria-expanded","false"));
    }
    @Test void ss03() {
        click("[data-tab=climate]");
        assertTrue(attr("[data-tab=climate]","aria-selected","true"));
        click("[data-tab=airflow]");
        assertTrue(attr("[data-tab=airflow]","aria-selected","true"));
        assertTrue(attr("[data-tab=climate]","aria-selected","false"));
    }
    @Test void ss04() {
        click("[data-tab=airflow]");
        String slider = "[data-slider=airflow]";
        el(slider).sendKeys(Keys.HOME);
        expect("Fan turns off", () -> el("#chip-airflow").getText().equalsIgnoreCase("Off"));
        el(slider).sendKeys(Keys.END);
        expect("Fan reaches level 5", () -> el("#chip-airflow").getText().contains("5"));
    }
    @Test void ss05() {
        click(".room-step-compact[data-room-step='1']");
        expect("Office opens", () -> el("#room-picker-label").getText().contains("Office"));
        click(".room-step-compact[data-room-step='-1']");
        expect("Living Room returns", () -> el("#room-picker-label").getText().equals("Living Room"));
    }
    void tab(String key) { click("[data-tab="+key+"]"); }
    void chip(String key,String expected) {
        expect(key+" should read "+expected,()->el("#chip-"+key).getText().equals(expected));
    }
    void limits(String key,String low,String high) {
        tab(key);
        String slider="[data-slider="+key+"]";
        el(slider).sendKeys(Keys.HOME);
        chip(key,low);
        el(slider).sendKeys(Keys.END);
        chip(key,high);
    }
    void set(String key,String value) { click("#primary-control [data-set='"+key+":"+value+"']"); }
    @Test void ss06(){ limits("ambient","0%","100%"); }
    @Test void ss07(){ limits("climate","16°C","30°C"); }
    @Test void ss08(){
        tab("drapes");
        set("drapes","open");chip("drapes","Open");
        set("drapes","closed");chip("drapes","Closed");
    }
    @Test void ss09(){
        tab("access");
        set("access","locked");chip("access","Secured");
        assertFalse(el("[data-door-motion]").isEnabled());
        set("access","unlocked");chip("access","Unlocked");
        assertTrue(el("[data-door-motion]").isEnabled());
    }
    @Test void ss10(){
        tab("media");
        assertFalse(el("#parida-real-tv-enabled").isSelected(),"TV must be in simulation mode");
        set("media","false");chip("media","Standby");
        set("media","true");chip("media","Playing");
    }
    @Test void ss11(){
        for(String mood:new String[]{"day","night","sunset"}){
            click("[data-mood="+mood+"]");
            assertTrue(attr("[data-mood="+mood+"]","aria-pressed","true"));
            assertEquals(1,driver.findElements(org.openqa.selenium.By.cssSelector("[data-mood][aria-pressed=true]")).size());
        }
    }
    @Test void ss12(){
        for(String action:new String[]{"none","all"}){
            click("[data-layers="+action+"]");
            for(String layer:new String[]{"door","tv","ac","fan","drapes"})
                assertTrue(attr("[data-layer="+layer+"]","aria-pressed",String.valueOf(action.equals("all"))),layer);
        }
    }
    @Test void ss13(){
        click("[data-scene=energy]");
        chip("ambient","25%");chip("climate","27°C");chip("airflow","Level 1");chip("media","Standby");
    }
    @Test void ss14(){
        click("[data-scene=security]");
        chip("access","Secured");chip("airflow","Off");chip("climate","Off");chip("drapes","Closed");
    }
    @Test void ss15(){
        click("[data-scene=movie]");
        chip("ambient","15%");chip("media","Playing");chip("climate","24°C");chip("drapes","Closed");
    }
    @Test void ss16(){
        click("[data-scene=welcome]");
        chip("ambient","80%");chip("access","Unlocked");chip("media","Standby");chip("drapes","Open");
    }
    void room(int direction,String name) {
        String button=".room-step-compact[data-room-step='"+direction+"']";
        click(button);
        expect("Room "+name,()->el("#room-picker-label").getText().contains(name)
                && attr(button,"aria-disabled","false"));
    }
    void office(String preset){
        room(1,"Office");
        try {
            click("[data-office-scene="+preset+"]");
            switch(preset){
                case "work" -> {chip("ambient","100%");chip("climate","24°C");chip("airflow","Level 3");}
                case "meeting" -> {chip("ambient","70%");chip("drapes","Half open");chip("airflow","Level 2");}
                case "presentation" -> {chip("ambient","35%");chip("climate","23°C");chip("drapes","Closed");}
                case "afterhours" -> {chip("ambient","OFF");chip("climate","Off");chip("media","Standby");}
            }
        } finally {room(-1,"Living Room");}
    }
    @Test void ss17(){office("work");}
    @Test void ss18(){office("meeting");}
    @Test void ss19(){office("presentation");}
    @Test void ss20(){office("afterhours");}
    @Test void ss21(){room(1,"Office");room(1,"Floor");room(1,"Living Room");}
    @Test void ss22(){
        click(".tour-launch");
        expect("Tour entry appears",()->el(".entry-button").isDisplayed());
        click(".tour-exit:not(.tour-center)");
        expect("Workspace restored",()->!el(".entry-button").isDisplayed() && el(".tour-launch").isDisplayed());
    }
}
