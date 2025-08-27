import pytest
from selenium import webdriver
from selenium.webdriver.common.by import By


# ---------- Fixture to initiate and close the WebDriver ----------
@pytest.fixture
def driver():
    driver = webdriver.Chrome()
    driver.maximize_window()
    yield driver
    driver.quit()


# ---------- Test Case to Verify W3Schools Logo ----------
def test_w3schools_logo_check(driver):
    driver.get("https://www.w3schools.com/")
    logo = driver.find_element(By.XPATH, "//a[@id='w3-logo']")
    assert logo.is_displayed(), "W3Schools logo is not displayed on the homepage"
