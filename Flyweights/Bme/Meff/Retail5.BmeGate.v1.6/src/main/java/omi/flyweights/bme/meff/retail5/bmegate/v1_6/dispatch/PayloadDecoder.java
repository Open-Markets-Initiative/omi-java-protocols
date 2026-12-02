package omi.flyweights.bme.meff.retail5.bmegate.v1_6.dispatch;

import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.FamilyStatusMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.HeartbeatMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.IndicationOfInterestMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.LogonResponseMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.LogoutResponseMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.NetworkStatusMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.NewsMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.RfqMarketPreTransparencyInformationMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.SecurityListCancellationReportMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.SecurityListMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.SecurityListUpdateReportMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.SecurityStatusMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.StatisticsMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.TopOfBookRetail5LevelsMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.TopOfBookRetailMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.TradeMarketPostTransparencyInformationTopOfBookMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.TradeTradeAmendmentOrCancellationMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.messages.application.TradingSessionStatusMessage;
import omi.flyweights.bme.meff.retail5.bmegate.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonResponseMessage logonResponseMessage = new LogonResponseMessage();

    private final LogoutResponseMessage logoutResponseMessage = new LogoutResponseMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final NetworkStatusMessage networkStatusMessage = new NetworkStatusMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    private final SecurityListCancellationReportMessage securityListCancellationReportMessage = new SecurityListCancellationReportMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final SecurityListMessage securityListMessage = new SecurityListMessage();

    private final SecurityListUpdateReportMessage securityListUpdateReportMessage = new SecurityListUpdateReportMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final FamilyStatusMessage familyStatusMessage = new FamilyStatusMessage();

    private final TradeMarketPostTransparencyInformationTopOfBookMessage tradeMarketPostTransparencyInformationTopOfBookMessage = new TradeMarketPostTransparencyInformationTopOfBookMessage();

    private final TradeTradeAmendmentOrCancellationMessage tradeTradeAmendmentOrCancellationMessage = new TradeTradeAmendmentOrCancellationMessage();

    private final IndicationOfInterestMessage indicationOfInterestMessage = new IndicationOfInterestMessage();

    private final RfqMarketPreTransparencyInformationMessage rfqMarketPreTransparencyInformationMessage = new RfqMarketPreTransparencyInformationMessage();

    private final TopOfBookRetailMessage topOfBookRetailMessage = new TopOfBookRetailMessage();

    private final TopOfBookRetail5LevelsMessage topOfBookRetail5LevelsMessage = new TopOfBookRetail5LevelsMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.bme.meff.retail5.bmegate.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logonResponseMessage.wrap(buffer, offset, end);
            return logonResponseMessage;
        }
        if (messageType == 11L) {
            logoutResponseMessage.wrap(buffer, offset, end);
            return logoutResponseMessage;
        }
        if (messageType == 48L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (messageType == 10L) {
            networkStatusMessage.wrap(buffer, offset, end);
            return networkStatusMessage;
        }
        if (messageType == 104L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (messageType == 66L) {
            newsMessage.wrap(buffer, offset, end);
            return newsMessage;
        }
        if (messageType == 120L) {
            securityListCancellationReportMessage.wrap(buffer, offset, end);
            return securityListCancellationReportMessage;
        }
        if (messageType == 132L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (messageType == 121L) {
            securityListMessage.wrap(buffer, offset, end);
            return securityListMessage;
        }
        if (messageType == 128L) {
            securityListUpdateReportMessage.wrap(buffer, offset, end);
            return securityListUpdateReportMessage;
        }
        if (messageType == 102L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (messageType == 137L) {
            familyStatusMessage.wrap(buffer, offset, end);
            return familyStatusMessage;
        }
        if (messageType == 16L) {
            tradeMarketPostTransparencyInformationTopOfBookMessage.wrap(buffer, offset, end);
            return tradeMarketPostTransparencyInformationTopOfBookMessage;
        }
        if (messageType == 24L) {
            tradeTradeAmendmentOrCancellationMessage.wrap(buffer, offset, end);
            return tradeTradeAmendmentOrCancellationMessage;
        }
        if (messageType == 54L) {
            indicationOfInterestMessage.wrap(buffer, offset, end);
            return indicationOfInterestMessage;
        }
        if (messageType == 133L) {
            rfqMarketPreTransparencyInformationMessage.wrap(buffer, offset, end);
            return rfqMarketPreTransparencyInformationMessage;
        }
        if (messageType == 145L) {
            topOfBookRetailMessage.wrap(buffer, offset, end);
            return topOfBookRetailMessage;
        }
        if (messageType == 146L) {
            topOfBookRetail5LevelsMessage.wrap(buffer, offset, end);
            return topOfBookRetail5LevelsMessage;
        }
        return null;
    }
}
