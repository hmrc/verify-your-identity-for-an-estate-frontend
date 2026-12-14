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

import views.ViewSpecBase
import views.html.components.HeadingWithCaption

class HeadingWithCaptionSpec extends ViewSpecBase {

  private val headingPrefix: String = "index"
  private val captionPrefix: String = "utr"
  private val captionParam: String  = "1234567890"

  "HeadingWithCaption component" must {

    "render heading with caption via apply" in {
      val view = viewFor[HeadingWithCaption](Some(emptyUserAnswers))

      val doc = asDocument(view(headingPrefix, captionPrefix, captionParam = Some(captionParam)))

      assertRenderedByCssSelector(doc, "h1.govuk-heading-l")
      assertRenderedByClass(doc, "govuk-caption-l")
      assertNotRenderedByClass(doc, "govuk-visually-hidden")
      assertContainsText(doc, messages(s"$captionPrefix.caption", captionParam))
      assertContainsText(doc, messages(s"$headingPrefix.heading"))
    }

    "render via Twirl render method" in {
      val view = viewFor[HeadingWithCaption](Some(emptyUserAnswers))

      val doc = asDocument(
        view.render(headingPrefix, captionPrefix, None, Some(captionParam), hiddenText = true, messages)
      )

      assertRenderedByCssSelector(doc, "h1.govuk-heading-l")
      assertRenderedByClass(doc, "govuk-caption-l")
      assertRenderedByClass(doc, "govuk-visually-hidden")
      assertContainsText(doc, messages(s"$captionPrefix.caption", captionParam))
      assertContainsText(doc, messages(s"$headingPrefix.heading"))
    }

    "render via Twirl f method" in {
      val view = viewFor[HeadingWithCaption](Some(emptyUserAnswers))

      val doc = asDocument(view.f(headingPrefix, captionPrefix, None, Some(captionParam), false)(messages))

      assertRenderedByCssSelector(doc, "h1.govuk-heading-l")
      assertRenderedByClass(doc, "govuk-caption-l")
      assertNotRenderedByClass(doc, "govuk-visually-hidden")
      assertContainsText(doc, messages(s"$captionPrefix.caption", captionParam))
      assertContainsText(doc, messages(s"$headingPrefix.heading"))
    }
  }

}
