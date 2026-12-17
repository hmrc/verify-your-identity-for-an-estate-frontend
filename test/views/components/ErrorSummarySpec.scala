/*
 * Copyright 2026 HM Revenue & Customs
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

package views.components

import play.api.data.FormError
import views.ViewSpecBase
import views.html.components.ErrorSummary

class ErrorSummarySpec extends ViewSpecBase {

  "ErrorSummary component" must {

    "render nothing when no errors are present via apply" in {
      val view = viewFor[ErrorSummary](Some(emptyUserAnswers))

      val doc = asDocument(view(Seq.empty))

      assertNotRenderedByCssSelector(doc, ".govuk-error-summary")
    }

    "render an error summary via Twirl render method" in {
      val view = viewFor[ErrorSummary](Some(emptyUserAnswers))

      val doc = asDocument(view.render(Seq(FormError("value", "error.required")), Nil, true, messages))

      assertRenderedByCssSelector(doc, ".govuk-error-summary")
      assertContainsText(doc, messages("error.summary.title"))
    }

    "render an error summary via Twirl f method" in {
      val view = viewFor[ErrorSummary](Some(emptyUserAnswers))

      val doc = asDocument(view.f(Seq(FormError("value", "error.required")), Nil, true)(messages))

      assertRenderedByCssSelector(doc, ".govuk-error-summary")
      assertContainsText(doc, messages("error.summary.title"))
    }
  }

}
