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
import uk.gov.hmrc.perftests.euvat.requests.ClaimDetailsRequests.getNewFlow

object ManageRequests extends ServicesConfiguration with EUVATPerformanceTestBase {

  val getManageEUVATFrontend: HttpRequestBuilder =
    http("[get ] Manage EUVAT Frontend")
      .get(euvatMgmtFrontendUrl)
      .check(status.is(303))

  val getManageEUVATClaimPage: HttpRequestBuilder =
    http("[get ] Claim an EU VAT refund")
      .get(euvatMgmtFrontendUrl + "/999900001/claim-eu-vat-refund")
      .check(status.is(200))

  val getViewClaimSummary: HttpRequestBuilder =
    http("[get ] View the claim summary")
      .get(euvatFilingFrontendUrl + "/view/claim/108")
      .check(status.is(200))

  val getViewPurchaseAndImportSummary: HttpRequestBuilder =
    http("[get ] View purchases and imports summary")
      .get(euvatFilingFrontendUrl + "/view/purchases-imports/108")
      .check(status.is(200))

  val getViewImportDetails: HttpRequestBuilder =
    http("[get ] Import details page")
      .get(euvatFilingFrontendUrl + "/view/import/108/4")
      .check(status.is(200))

  val getViewSupportingDocuments: HttpRequestBuilder =
    http("[get ] View the added supporting documents")
      .get(euvatFilingFrontendUrl + "/view/supporting-documents/108")
      .check(status.is(200))

  val getAmendSubmittedClaim: HttpRequestBuilder =
    http("[get ] Amend submitted claim page")
      .get(euvatFilingFrontendUrl + "/amend/submitted-claim/108")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postAmendSubmittedClaim: HttpRequestBuilder =
    http("[post] Amend submitted claim page")
      .post(euvatFilingFrontendUrl + "/amend/submitted-claim/108")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val ManageJourney: List[HttpRequestBuilder] = List(
    getManageEUVATFrontend,
    getManageEUVATClaimPage
  )

  val ViewSubmittedClaim: List[HttpRequestBuilder] = List(
    getViewClaimSummary,
    getViewPurchaseAndImportSummary,
    // This getNewFlow step is to be removed after view link for previous records has been correctly coded and wired (This is a temporary solution)
    getNewFlow,
    getViewImportDetails,
    getViewPurchaseAndImportSummary,
    getViewClaimSummary,
    getViewSupportingDocuments
  )

  val AmendSubmittedClaim: List[HttpRequestBuilder] = List(
    getAmendSubmittedClaim,
    postAmendSubmittedClaim
  )

}
