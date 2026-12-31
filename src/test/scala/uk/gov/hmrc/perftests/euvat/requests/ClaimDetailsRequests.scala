/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.perftests.euvat.requests

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.http.request.builder.HttpRequestBuilder
import uk.gov.hmrc.performance.conf.ServicesConfiguration
import java.time.LocalDate

object ClaimDetailsRequests extends ServicesConfiguration with EUVATPerformanceTestBase {

  val getNewFlow: HttpRequestBuilder =
    http("[get ] New flow")
      .get(euvatFilingFrontendUrl + "/999900001/-1?flow=new")
      .check(status.is(303))

  val getMakeANewEUVATClaimPage: HttpRequestBuilder =
    http("[get ] Make a claim for an EU VAT refund page")
      .get(euvatFilingFrontendUrl + "/make-claim")
      .check(status.is(200))

  val getWhichEUMemberStateAreYouClaimingBackVATFrom: HttpRequestBuilder =
    http("[get ] Which EU member state are you claiming back VAT from? page")
      .get(euvatFilingFrontendUrl + "/claim-details/eu-member-state")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhichEUMemberStateAreYouClaimingBackVATFrom(name: String): HttpRequestBuilder =
    http("[post] Which EU member state are you claiming back VAT from? page")
      .post(euvatFilingFrontendUrl + "/claim-details/eu-member-state")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeWhichEUMemberStateAreYouClaimingBackVATFrom: HttpRequestBuilder =
    http("[get ] Change Which EU member state are you claiming back VAT from? page")
      .get(euvatFilingFrontendUrl + "/claim-details/change-eu-member-state")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeWhichEUMemberStateAreYouClaimingBackVATFrom(name: String): HttpRequestBuilder =
    http("[post] Change Which EU member state are you claiming back VAT from? page")
      .post(euvatFilingFrontendUrl + "/claim-details/change-eu-member-state")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getWhichLanguageDoYouWantToUseForThisClaim: HttpRequestBuilder =
    http("[get ] Which language do you want to use for this claim? page")
      .get(euvatFilingFrontendUrl + "/claim-details/language")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhichLanguageDoYouWantToUseForThisClaim(option: String): HttpRequestBuilder =
    http("[post] Which language do you want to use for this claim? page")
      .post(euvatFilingFrontendUrl + "/claim-details/language")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeWhichLanguageDoYouWantToUseForThisClaim: HttpRequestBuilder =
    http("[get ] Change Which language do you want to use for this claim? page")
      .get(euvatFilingFrontendUrl + "/claim-details/change-language")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeWhichLanguageDoYouWantToUseForThisClaim(option: String): HttpRequestBuilder =
    http("[post] Change Which language do you want to use for this claim? page")
      .post(euvatFilingFrontendUrl + "/claim-details/change-language")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getRefundPeriod: HttpRequestBuilder =
    http("[get ] Refund Period page")
      .get(euvatFilingFrontendUrl + "/claim-details/refund-period")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  private def isOnOrBefore30September(today: LocalDate): Boolean =
    !today.isAfter(LocalDate.of(today.getYear, 9, 30))

  private def dynamicRefundYear(today: LocalDate = LocalDate.now()): String =
    if (isOnOrBefore30September(today)) (today.getYear - 1).toString
    else today.getYear.toString

  def postRefundPeriod(
    startMonth: String,
    endMonth: String
  ): HttpRequestBuilder = {
    val refundYear = dynamicRefundYear()

    http("[post] Refund Period page")
      .post(euvatFilingFrontendUrl + "/claim-details/refund-period")
      .formParam("start.month", startMonth)
      .formParam("start.year", refundYear)
      .formParam("end.month", endMonth)
      .formParam("end.year", refundYear)
      .formParam("csrfToken", s"#{csrfToken}")
      .check(status.is(303))
  }

  val getChangeRefundPeriod: HttpRequestBuilder =
    http("[get ] Change Refund Period page")
      .get(euvatFilingFrontendUrl + "/claim-details/change-refund-period")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeRefundPeriod(
    startMonth: String,
    endMonth: String
  ): HttpRequestBuilder = {
    val refundYear = dynamicRefundYear()

    http("[post] Change Refund Period page")
      .post(euvatFilingFrontendUrl + "/claim-details/change-refund-period")
      .formParam("start.month", startMonth)
      .formParam("start.year", refundYear)
      .formParam("end.month", endMonth)
      .formParam("end.year", refundYear)
      .formParam("csrfToken", s"#{csrfToken}")
      .check(status.is(303))
  }

  val getHowShouldWeContactYouAboutThisClaim: HttpRequestBuilder =
    http("[get ] How should we contact you about this claim? page")
      .get(euvatFilingFrontendUrl + "/claim-details/contact-details")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postHowShouldWeContactYouAboutThisClaim(email: String, telephone: String): HttpRequestBuilder =
    http("[post] How should we contact you about this claim? page")
      .post(euvatFilingFrontendUrl + "/claim-details/contact-details")
      .formParam("contactEmail", email)
      .formParam("contactTelephone", telephone)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeHowShouldWeContactYouAboutThisClaim: HttpRequestBuilder =
    http("[get ] Change How should we contact you about this claim? page")
      .get(euvatFilingFrontendUrl + "/claim-details/change-contact-details")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeHowShouldWeContactYouAboutThisClaim(email: String, telephone: String): HttpRequestBuilder =
    http("[post] Change How should we contact you about this claim? page")
      .post(euvatFilingFrontendUrl + "/claim-details/change-contact-details")
      .formParam("contactEmail", email)
      .formParam("contactTelephone", telephone)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getBusinessActivityOne: HttpRequestBuilder =
    http("[get ] Business activity (1) for this claim page")
      .get(euvatFilingFrontendUrl + "/claim-details/business-activity")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postBusinessActivityOne(option: String): HttpRequestBuilder =
    http("[post] Business activity (1) for this claim page")
      .post(euvatFilingFrontendUrl + "/claim-details/business-activity")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeBusinessActivityOne: HttpRequestBuilder =
    http("[get ] Business activity (1) for this claim page")
      .get(euvatFilingFrontendUrl + "/claim-details/change-business-activity")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeBusinessActivityOne(option: String): HttpRequestBuilder =
    http("[post] Business activity (1) for this claim page")
      .post(euvatFilingFrontendUrl + "/claim-details/change-business-activity")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getWhatIsTheSecondSICCode: HttpRequestBuilder =
    http("[get ] What is the second SIC code? page")
      .get(euvatFilingFrontendUrl + "/claim-details/second-SIC-code")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhatIsTheSecondSICCode(businessActivityCode2: String): HttpRequestBuilder =
    http("[post] What is the second SIC code? page")
      .post(euvatFilingFrontendUrl + "/claim-details/second-SIC-code")
      .formParam("value", businessActivityCode2)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeSecondSICCode: HttpRequestBuilder =
    http("[get ] Change What is the second SIC code? page")
      .get(euvatFilingFrontendUrl + "/claim-details/change-second-SIC-code")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeSecondSICCode(businessActivityCode2: String): HttpRequestBuilder =
    http("[post] Change What is the second SIC code? page")
      .post(euvatFilingFrontendUrl + "/claim-details/change-second-SIC-code")
      .formParam("value", businessActivityCode2)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getRemoveSecondSICCode: HttpRequestBuilder =
    http("[get ] Are you sure you want to remove the second SIC code? page")
      .get(euvatFilingFrontendUrl + "/claim-details/remove-second-SIC-code")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postRemoveSecondSICCode(option: String): HttpRequestBuilder =
    http("[post] Are you sure you want to remove the second SIC code? page")
      .post(euvatFilingFrontendUrl + "/claim-details/remove-second-SIC-code")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getBusinessActivityTwo: HttpRequestBuilder =
    http("[get ] Business activity (2) for this claim page")
      .get(euvatFilingFrontendUrl + "/claim-details/business-activity-2")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postBusinessActivityTwo(option: String): HttpRequestBuilder =
    http("[post] Business activity (2) for this claim page")
      .post(euvatFilingFrontendUrl + "/claim-details/business-activity-2")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getWhatIsTheThirdSICCode: HttpRequestBuilder =
    http("[get ] What is the third SIC code? page")
      .get(euvatFilingFrontendUrl + "/claim-details/third-SIC-code")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhatIsTheThirdSICCode(businessActivityCode3: String): HttpRequestBuilder =
    http("[post] What is the third SIC code? page")
      .post(euvatFilingFrontendUrl + "/claim-details/third-SIC-code")
      .formParam("value", businessActivityCode3)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeThirdSICCode: HttpRequestBuilder =
    http("[get ] Change What is the third SIC code? page")
      .get(euvatFilingFrontendUrl + "/claim-details/change-third-SIC-code")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeThirdSICCode(businessActivityCode3: String): HttpRequestBuilder =
    http("[post] Change What is the third SIC code? page")
      .post(euvatFilingFrontendUrl + "/claim-details/change-third-SIC-code")
      .formParam("value", businessActivityCode3)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getRemoveThirdSICCode: HttpRequestBuilder =
    http("[get ] Are you sure you want to remove the third SIC code? page")
      .get(euvatFilingFrontendUrl + "/claim-details/remove-third-SIC-code")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postRemoveThirdSICCode(option: String): HttpRequestBuilder =
    http("[post] Are you sure you want to remove the third SIC code? page")
      .post(euvatFilingFrontendUrl + "/claim-details/remove-third-SIC-code")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getBusinessActivityThree: HttpRequestBuilder =
    http("[get ] Business activity (3) for this claim page")
      .get(euvatFilingFrontendUrl + "/claim-details/business-activity-3")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postBusinessActivityThree: HttpRequestBuilder =
    http("[post] Business activity (3) for this claim page")
      .post(euvatFilingFrontendUrl + "/claim-details/business-activity-3")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getCheckYourClaimDetails: HttpRequestBuilder =
    http("[get ] Check your claim details page")
      .get(euvatFilingFrontendUrl + "/claim-details/check-your-answers")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postCheckYourClaimDetails: HttpRequestBuilder =
    http("[post] Check your claim details page")
      .post(euvatFilingFrontendUrl + "/claim-details/check-your-answers")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getDeleteEUMemberState: HttpRequestBuilder =
    http("[get ] Delete EU member state details page")
      .get(euvatFilingFrontendUrl + "/claim-details/cannot-change-eu-state")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postDeleteEUMemberState(option: String): HttpRequestBuilder =
    http("[post] Delete EU member state details page")
      .post(euvatFilingFrontendUrl + "/claim-details/cannot-change-eu-state")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getDeleteClaim: HttpRequestBuilder =
    http("[get ] Delete claim page")
      .get(euvatFilingFrontendUrl + "/delete-claim")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postDeleteClaim(option: String): HttpRequestBuilder =
    http("[post] Delete claim page")
      .post(euvatFilingFrontendUrl + "/delete-claim")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getCheckRefundDate: HttpRequestBuilder =
    http("[get ] Are you sure the refund period is correct page")
      .get(euvatFilingFrontendUrl + "/warning/refund-period-too-short")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postCheckRefundDate: HttpRequestBuilder =
    http("[post] Are you sure the refund period is correct page")
      .post(euvatFilingFrontendUrl + "/warning/refund-period-too-short")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val AddClaimDetailsJourney: List[HttpRequestBuilder] = List(
    getNewFlow,
    getMakeANewEUVATClaimPage,
    getWhichEUMemberStateAreYouClaimingBackVATFrom,
    postWhichEUMemberStateAreYouClaimingBackVATFrom("HR"),
    getRefundPeriod,
    postRefundPeriod("01", "02"),
    getCheckRefundDate,
    postCheckRefundDate,
    getHowShouldWeContactYouAboutThisClaim,
    postHowShouldWeContactYouAboutThisClaim("Test123@test.com", "01234567890"),
    getBusinessActivityOne,
    postBusinessActivityOne("true"),
    getWhatIsTheSecondSICCode,
    postWhatIsTheSecondSICCode("2222"),
    getBusinessActivityTwo,
    postBusinessActivityTwo("true"),
    getWhatIsTheThirdSICCode,
    postWhatIsTheThirdSICCode("3333"),
    getBusinessActivityThree,
    postBusinessActivityThree,
//      Change member state
    getCheckYourClaimDetails,
    getChangeWhichEUMemberStateAreYouClaimingBackVATFrom,
    postChangeWhichEUMemberStateAreYouClaimingBackVATFrom("EE"),
    getChangeWhichLanguageDoYouWantToUseForThisClaim,
    postChangeWhichLanguageDoYouWantToUseForThisClaim("estonian"),
    getChangeRefundPeriod,
    postChangeRefundPeriod("02", "04"),
    getCheckYourClaimDetails,
//      Save Claim details
    postCheckYourClaimDetails,
    getMakeANewEUVATClaimPage,
    getCheckYourClaimDetails,
//      Change language
    getChangeWhichLanguageDoYouWantToUseForThisClaim,
    postChangeWhichLanguageDoYouWantToUseForThisClaim("english"),
    getCheckYourClaimDetails,
//      Change refund period
    getChangeRefundPeriod,
    postChangeRefundPeriod("07", "09"),
    getCheckYourClaimDetails,
//      Change contact details
    getChangeHowShouldWeContactYouAboutThisClaim,
    postChangeHowShouldWeContactYouAboutThisClaim("Test123@test.com", "01234567890"),
    getCheckYourClaimDetails,
//      Change SIC codes
    getBusinessActivityThree,
    getChangeThirdSICCode,
    postChangeThirdSICCode("5555"),
    getBusinessActivityThree,
    getChangeSecondSICCode,
    postChangeSecondSICCode("4444"),
    getBusinessActivityThree,
    postBusinessActivityThree,
    postCheckYourClaimDetails,
    getMakeANewEUVATClaimPage
  )

  val AddClaimDetailsJourneyForGermany: List[HttpRequestBuilder] = List(
    getNewFlow,
    getMakeANewEUVATClaimPage,
    getWhichEUMemberStateAreYouClaimingBackVATFrom,
    postWhichEUMemberStateAreYouClaimingBackVATFrom("DE"),
    getWhichLanguageDoYouWantToUseForThisClaim,
    postWhichLanguageDoYouWantToUseForThisClaim("english"),
    getRefundPeriod,
    postRefundPeriod("01", "03"),
    getHowShouldWeContactYouAboutThisClaim,
    postHowShouldWeContactYouAboutThisClaim("Test123@test.com", "01234567890"),
    getBusinessActivityOne,
    postBusinessActivityOne("false"),
    getCheckYourClaimDetails,
    postCheckYourClaimDetails,
    getMakeANewEUVATClaimPage,
//      Add SIC codes
    postCheckYourClaimDetails,
    getBusinessActivityOne,
    postBusinessActivityOne("true"),
    getWhatIsTheSecondSICCode,
    postWhatIsTheSecondSICCode("2222"),
    getBusinessActivityTwo,
    postBusinessActivityTwo("true"),
    getWhatIsTheThirdSICCode,
    postWhatIsTheThirdSICCode("3333"),
    getBusinessActivityThree,
    postBusinessActivityThree,
    postCheckYourClaimDetails,
    getMakeANewEUVATClaimPage,
    //    Remove SIC codes
    postCheckYourClaimDetails,
    getBusinessActivityThree,
    getRemoveThirdSICCode,
    postRemoveThirdSICCode("true"),
    getBusinessActivityTwo,
    getRemoveSecondSICCode,
    postRemoveSecondSICCode("true"),
    getBusinessActivityOne,
    postBusinessActivityOne("false"),
    postCheckYourClaimDetails,
    getMakeANewEUVATClaimPage
  )

  val DeleteClaimDetails: List[HttpRequestBuilder] = List(
    getNewFlow,
    getMakeANewEUVATClaimPage,
    getWhichEUMemberStateAreYouClaimingBackVATFrom,
    postWhichEUMemberStateAreYouClaimingBackVATFrom("FR"),
    getWhichLanguageDoYouWantToUseForThisClaim,
    postWhichLanguageDoYouWantToUseForThisClaim("english"),
    getRefundPeriod,
    postRefundPeriod("02", "04"),
    getHowShouldWeContactYouAboutThisClaim,
    postHowShouldWeContactYouAboutThisClaim("Test123@test.com", "01234567890"),
    getBusinessActivityOne,
    postBusinessActivityOne("false"),
    getCheckYourClaimDetails,
    postCheckYourClaimDetails,
    getMakeANewEUVATClaimPage,
    postCheckYourClaimDetails,
    getDeleteEUMemberState,
    postDeleteEUMemberState("true")
  )

  val DeleteDraftClaim: List[HttpRequestBuilder] = List(
    getNewFlow,
    getMakeANewEUVATClaimPage,
    getWhichEUMemberStateAreYouClaimingBackVATFrom,
    postWhichEUMemberStateAreYouClaimingBackVATFrom("HR"),
    getRefundPeriod,
    postRefundPeriod("02", "04"),
    getHowShouldWeContactYouAboutThisClaim,
    postHowShouldWeContactYouAboutThisClaim("Test123@test.com", "01234567890"),
    getBusinessActivityOne,
    postBusinessActivityOne("false"),
    getCheckYourClaimDetails,
    postCheckYourClaimDetails,
    getMakeANewEUVATClaimPage,
    getDeleteClaim,
    postDeleteClaim("true")
  )
}
