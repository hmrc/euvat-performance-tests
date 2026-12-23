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

object ManageRequests extends ServicesConfiguration with EUVATPerformanceTestBase {

  val getManageEUVATFrontend: HttpRequestBuilder =
    http("[get ] Manage EUVAT Frontend")
      .get(euvatMgmtFrontendUrl)
      .check(status.is(303))

  val getManageEUVATClaimPage: HttpRequestBuilder =
    http("[get ] Claim an EU VAT refund")
      .get(euvatMgmtFrontendUrl + "/trader/999900001/claim-eu-vat-refund")
      .check(status.is(200))

  //This is to be removed after view link for previous records has been correctly coded and wired (This is a temporary solution)
  val taskList: HttpRequestBuilder =
    http("[get ] Task List page")
      .get(euvatFilingFrontendUrl + "/make-claim-eu-vat-refund")
      .check(status.is(200))

  val getViewClaimSummary: HttpRequestBuilder =
    http("[get ] View the claim summary")
      .get(euvatFilingFrontendUrl + "/view/claim-summary/777")
      .check(status.is(200))

  val getViewPurchaseAndImportSummary: HttpRequestBuilder =
    http("[get ] View the added purchases and imports")
      .get(euvatFilingFrontendUrl + "/view/purchases-imports/777")
      .check(status.is(200))

  val getViewSavedImportSummary: HttpRequestBuilder =
    http("[get ] Import detail page")
      .get(euvatFilingFrontendUrl + "/import/view/777/4")
      .check(status.is(200))

  // uncomment the below after DTR-10725 is complete

//  val getViewSupportingDocuments: HttpRequestBuilder =
//    http("[get ] View the added supporting documents")
//      .get(euvatFilingFrontendUrl + "/view/supporting-documents/777")
//      .check(status.is(200))

  val ManageJourney: List[HttpRequestBuilder] = List(
    getManageEUVATFrontend,
    getManageEUVATClaimPage
  )

  val ViewClaimSummary: List[HttpRequestBuilder] = List(
    //  View summary
    taskList,
    getViewClaimSummary,
    getViewPurchaseAndImportSummary,
    getViewSavedImportSummary

    // uncomment the below after DTR-10725 is complete
//    getViewSupportingDocuments
  )

}
